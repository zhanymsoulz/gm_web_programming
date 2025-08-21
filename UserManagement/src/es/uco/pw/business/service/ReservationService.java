package es.uco.pw.business.service;

import es.uco.pw.business.dto.ReservationDTO;
import es.uco.pw.business.dto.UserDTO;
import es.uco.pw.data.dao.ReservationDAO;
import es.uco.pw.data.dao.VoucherDAO;
import es.uco.pw.data.entities.*;

import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Service class for managing reservations.
 * Provides methods for creating, modifying, and deleting reservations.
 */
public class ReservationService {
    private final ReservationDAO reservationDAO;
    private final UserService userService;
    private final CourtService courtService;
    private final VoucherDAO voucherDAO;

    /**
     * Constructor that initializes dependencies.
     */
    public ReservationService() {
        this.reservationDAO = new ReservationDAO();
        this.userService = new UserService();
        this.courtService = new CourtService();
        this.voucherDAO = new VoucherDAO();
    }

    /**
     * Creates an individual reservation.
     *
     * @param reservationDTO the reservation details
     * @return true if the reservation is successful, false otherwise
     */
    public boolean makeIndividualReservation(ReservationDTO reservationDTO) {
        UserDTO user = userService.getUserByEmail(reservationDTO.getUserId());
        if (user == null) {
            System.out.println("Error: User does not exist. Please register before making a reservation.");
            return false;
        }

        if (reservationDTO.getReservationDate().isBefore(LocalDate.now())) {
            System.out.println("Error: Reservation date cannot be in the past.");
            return false;
        }

        if (!userService.isAdult(user.getBirthDate())) {
            System.out.println("Error: Only adults are allowed to make reservations.");
            return false;
        }

        try {
            if (courtService.getCourtByName(reservationDTO.getCourtName()) == null) {
                System.out.println("Error: Court does not exist.");
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

        if (!isEligibleToBook(reservationDTO.getReservationType(), reservationDTO.getCourtName(),
                reservationDTO.getNumberOfAdults(), reservationDTO.getNumberOfChildren())) {
            return false;
        }

        reservationDTO.setDiscount(calculateDiscount(reservationDTO.getUserId()));
        reservationDTO.setPrice(calculatePrice(reservationDTO.getDuration(), reservationDTO.getDiscount()));
        ReservationEntity reservationEntity = reservationDtoToEntityMapper(reservationDTO);

        return reservationDAO.insertReservation(reservationEntity);
    }

    /**
     * Creates a package reservation.
     *
     * @param reservationDTO the reservation details
     * @return true if the reservation is successful, false otherwise
     */
    public boolean makePackageReservation(ReservationDTO reservationDTO) {
        UserDTO user = userService.getUserByEmail(reservationDTO.getUserId());
        if (user == null) {
            System.out.println("Error: User does not exist. Please register before making a reservation.");
            return false;
        }

        if (reservationDTO.getReservationDate().isBefore(LocalDate.now())) {
            System.out.println("Error: Reservation date cannot be in the past.");
            return false;
        }

        if (!userService.isAdult(user.getBirthDate())) {
            System.out.println("Error: Only adults are allowed to make reservations.");
            return false;
        }

        try {
            if (courtService.getCourtByName(reservationDTO.getCourtName()) == null) {
                System.out.println("Error: Court does not exist.");
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

        if (!isEligibleToBook(reservationDTO.getReservationType(), reservationDTO.getCourtName(),
                reservationDTO.getNumberOfAdults(), reservationDTO.getNumberOfChildren())) {
            return false;
        }
        try {
			if(voucherDAO.getVoucher(reservationDTO.getPackageId())==null) {
				return false;
			}	
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		} 
        // Fixed discount for package reservations
        reservationDTO.setDiscount(0.05f);
        reservationDTO.setPrice(calculatePrice(reservationDTO.getDuration(), reservationDTO.getDiscount()));
        ReservationEntity reservationEntity = reservationDtoToEntityMapper(reservationDTO);

        return reservationDAO.insertReservation(reservationEntity);
    }

    /**
     * Retrieves a reservation by its ID.
     *
     * @param reservationId the reservation ID
     * @return the reservation details, or null if not found
     */
    public ReservationDTO getReservationById(int reservationId) {
        ReservationEntity reservationEntity = reservationDAO.getReservationById(reservationId);
        if (reservationEntity != null) {
            return reservationEntityToDtoMapper(reservationEntity);
        }
        return null;
    }

    /**
     * Modifies an individual reservation.
     *
     * @param reservationId    the reservation ID
     * @param numberOfAdults   the number of adults
     * @param numberOfChildren the number of children
     * @param courtName        the court name
     * @param duration         the duration of the reservation
     * @param reservationDate  the reservation date
     * @return true if the modification is successful, false otherwise
     */
    public boolean modifyIndividualReservation(int reservationId, int numberOfAdults, int numberOfChildren,
                                               String courtName, int duration, LocalDate reservationDate) {
        ReservationDTO reservationDTO = getReservationById(reservationId);
        if (reservationDTO == null) {
            return false;
        }

        if (!isEligibleToChange(reservationDTO.getReservationDate())) {
            System.out.println("Reservation not eligible to change.");
            return false;
        }

        try {
            if (courtService.getCourtByName(courtName) == null) {
                System.out.println("Error: Court does not exist.");
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

        if (!isEligibleToBook(reservationDTO.getReservationType(), courtName, numberOfAdults, numberOfChildren)) {
            return false;
        }

        reservationDTO.setNumberOfAdults(numberOfAdults);
        reservationDTO.setNumberOfChildren(numberOfChildren);
        reservationDTO.setCourtName(courtName);
        reservationDTO.setDuration(duration);
        reservationDTO.setReservationDate(reservationDate);
        reservationDTO.setDiscount(calculateDiscount(reservationDTO.getUserId()));
        reservationDTO.setPrice(calculatePrice(duration, reservationDTO.getDiscount()));

        try {
            return reservationDAO.updateReservation(reservationDtoToEntityMapper(reservationDTO));
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Modifies a package reservation.
     *
     * @param reservationId    the reservation ID
     * @param numberOfAdults   the number of adults
     * @param numberOfChildren the number of children
     * @param duration         the duration of the reservation
     * @param reservationDate  the reservation date
     * @return true if the modification is successful, false otherwise
     */
    public boolean modifyPackageReservation(int reservationId, int numberOfAdults, int numberOfChildren,
                                            int duration, LocalDate reservationDate) {
        try {
            ReservationDTO reservationDTO = getReservationById(reservationId);
            reservationDTO.setNumberOfAdults(numberOfAdults);
            reservationDTO.setNumberOfChildren(numberOfChildren);
            reservationDTO.setDuration(duration);
            reservationDTO.setReservationDate(reservationDate);
            reservationDTO.setDiscount(0.05f); // Fixed discount for package reservations
            reservationDTO.setPrice(calculatePrice(duration, reservationDTO.getDiscount()));

            return reservationDAO.updateReservation(reservationDtoToEntityMapper(reservationDTO));
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public List<ReservationDTO> getReservationsByDateRange(LocalDate startDate, LocalDate endDate) {
        List<ReservationDTO> reservationDTOs = new ArrayList<>();

        try {
            // Call the DAO method to get ReservationEntity objects
            List<ReservationEntity> reservations = reservationDAO.getReservationsByDateRange(
                Date.valueOf(startDate),
                Date.valueOf(endDate)
            );

            // Convert each ReservationEntity to ReservationDTO using the mapper
            for (ReservationEntity reservation : reservations) {
                ReservationDTO reservationDTO = reservationEntityToDtoMapper(reservation);
                reservationDTOs.add(reservationDTO);
            }
        } catch (Exception e) {
            System.err.println("Error fetching reservations by date range in Service layer: " + e.getMessage());
            e.printStackTrace();
        }

        return reservationDTOs;
    }

    /**
     * Deletes a reservation for a user.
     *
     * @param reservationId the reservation ID
     * @return true if the reservation is successfully deleted, false otherwise
     */
    public boolean deleteReservationUser(int reservationId) {
        if (!isEligibleToChange(getReservationById(reservationId).getReservationDate())) {
            return false;
        }
        try {
            return reservationDAO.deleteReservation(reservationId);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Checks if the booking is eligible based on the reservation type, court, and participants.
     */
    private boolean isEligibleToBook(String reservationType, String courtName, int numberOfAdults, int numberOfChildren) {
        try {
            int courtCapacity = courtService.getCourtByName(courtName).getMaxPlayers();

            if ("CHILDREN".equals(reservationType) && numberOfAdults > 0) {
                return false;
            }
            if ("ADULT".equals(reservationType) && numberOfChildren > 0) {
                return false;
            }
            if ((numberOfAdults + numberOfChildren) > courtCapacity) {
                return false;
            }

            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Checks if the reservation is eligible to change based on the date.
     */
    public boolean isEligibleToChange(LocalDate date) {
        return !date.equals(LocalDate.now().plusDays(1));
    }

    /**
     * Maps a ReservationDTO to a ReservationEntity.
     */
    public ReservationEntity reservationDtoToEntityMapper(ReservationDTO reservationDTO) {
        return new ReservationEntity(
                reservationDTO.getReservationId(),
                reservationDTO.getUserId(),
                reservationDTO.getReservationType(),
                reservationDTO.getNumberOfAdults(),
                reservationDTO.getNumberOfChildren(),
                reservationDTO.getCourtName(),
                reservationDTO.getDuration(),
                reservationDTO.getPrice(),
                reservationDTO.getDiscount(),
                reservationDTO.getReservationDate(),
                reservationDTO.getPackageId(),
                reservationDTO.getSessionNumber()
        );
    }

    /**
     * Maps a ReservationEntity to a ReservationDTO.
     */
    public ReservationDTO reservationEntityToDtoMapper(ReservationEntity reservationEntity) {
        return new ReservationDTO(
                reservationEntity.getReservationId(),
                reservationEntity.getUserId(),
                reservationEntity.getReservationType(),
                reservationEntity.getNumberOfAdults(),
                reservationEntity.getNumberOfChildren(),
                reservationEntity.getCourtName(),
                reservationEntity.getDuration(),
                reservationEntity.getPrice(),
                reservationEntity.getDiscount(),
                reservationEntity.getReservationDate(),
                reservationEntity.getPackageId(),
                reservationEntity.getSessionNumber()
        );
    }

    /**
     * Calculates the price based on duration and discount.
     */
    private float calculatePrice(int duration, float discount) {
        return ((float) duration / 3) * (1 - discount);
    }

    /**
     * Calculates the discount for a user based on their seniority.
     */
    private float calculateDiscount(String userId) {
        UserDTO user = userService.getUserByEmail(userId);
        if (user != null && userService.calculateSeniority(user) > 2) {
            return 0.1f; // 10% discount
        }
        return 0.0f;
    }
}
