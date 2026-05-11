package com.example.cinemabooking.config;

import com.example.cinemabooking.entity.*;
import com.example.cinemabooking.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private GenreRepository genreRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ShowTimeRepository showTimeRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Initialize in order to maintain referential integrity
        initializeGenres();
        initializeRooms();
        initializeMovies();
        initializeUsers();
        initializeShowTimes();
        initializeSeats();
        initializeBookings();
    }

    private void initializeGenres() {
        if (genreRepository.count() > 0) {
            return;
        }

        genreRepository.save(new Genre("Hành động", "Phim hành động"));
        genreRepository.save(new Genre("Phiêu lưu", "Phim phiêu lưu"));
        genreRepository.save(new Genre("Kinh dị", "Phim kinh dị"));
        genreRepository.save(new Genre("Hài kịch", "Phim hài kịch"));
        genreRepository.save(new Genre("Tình cảm", "Phim tình cảm"));
        genreRepository.save(new Genre("Khoa học viễn tưởng", "Phim khoa học viễn tưởng"));
        genreRepository.save(new Genre("Thần thoại", "Phim thần thoại"));
        genreRepository.save(new Genre("Tội phạm", "Phim tội phạm"));
        genreRepository.save(new Genre("Tâm lý", "Phim tâm lý"));
        genreRepository.save(new Genre("Anime", "Phim hoạt hình Anime"));
    }

    private void initializeRooms() {
        if (roomRepository.count() > 0) {
            return;
        }

        roomRepository.save(new Room("101", 100, "STANDARD"));
        roomRepository.save(new Room("102", 80, "STANDARD"));
        roomRepository.save(new Room("103", 120, "3D"));
        roomRepository.save(new Room("104", 50, "VIP"));
        roomRepository.save(new Room("105", 100, "STANDARD"));
        roomRepository.save(new Room("106", 80, "STANDARD"));
        roomRepository.save(new Room("201", 100, "STANDARD"));
        roomRepository.save(new Room("202", 100, "3D"));
    }

    private void initializeMovies() {
        if (movieRepository.count() > 0) {
            return;
        }

        Genre action = genreRepository.findByName("Hành động");
        Genre adventure = genreRepository.findByName("Phiêu lưu");
        Genre scifi = genreRepository.findByName("Khoa học viễn tưởng");
        Genre romance = genreRepository.findByName("Tình cảm");
        Genre horror = genreRepository.findByName("Kinh dị");
        Genre comedy = genreRepository.findByName("Hài kịch");
        Genre anime = genreRepository.findByName("Anime");

        Movie m1 = new Movie();
        m1.setTitle("Top Gun: Maverick");
        m1.setGenre(action);
        m1.setDirector("Joseph Kosinski");
        m1.setActors("Tom Cruise, Miles Teller");
        m1.setDuration(131);
        m1.setReleaseDate(LocalDate.of(2024, 5, 27));
        m1.setPoster("https://images.unsplash.com/photo-1518676590629-3dcbd9c5a5c9?q=80&w=1000");
        m1.setDescription("Một phi công phải đối mặt với quá khứ của mình khi được cử hành một cuộc không chiến nguy hiểm.");
        movieRepository.save(m1);

        Movie m2 = new Movie();
        m2.setTitle("Avatar: The Way of Water");
        m2.setGenre(scifi);
        m2.setDirector("James Cameron");
        m2.setActors("Sam Worthington, Zoe Saldana");
        m2.setDuration(192);
        m2.setReleaseDate(LocalDate.of(2023, 12, 15));
        m2.setPoster("https://images.unsplash.com/photo-1518676590629-3dcbd9c5a5c9?q=80&w=1000");
        m2.setDescription("Quay trở lại Pandora với thế giới nước tuyệt đẹp của loài Na'vi.");
        movieRepository.save(m2);

        Movie m3 = new Movie();
        m3.setTitle("Oppenheimer");
        m3.setGenre(action);
        m3.setDirector("Christopher Nolan");
        m3.setActors("Cillian Murphy, Emily Blunt");
        m3.setDuration(180);
        m3.setReleaseDate(LocalDate.of(2024, 7, 21));
        m3.setPoster("https://images.unsplash.com/photo-1518676590629-3dcbd9c5a5c9?q=80&w=1000");
        m3.setDescription("Câu chuyện về nhà vật lý hạt nhân J. Robert Oppenheimer.");
        movieRepository.save(m3);

        Movie m4 = new Movie();
        m4.setTitle("Barbie");
        m4.setGenre(comedy);
        m4.setDirector("Greta Gerwig");
        m4.setActors("Margot Robbie, Ryan Gosling");
        m4.setDuration(114);
        m4.setReleaseDate(LocalDate.of(2024, 7, 21));
        m4.setPoster("https://images.unsplash.com/photo-1518676590629-3dcbd9c5a5c9?q=80&w=1000");
        m4.setDescription("Báo phim về búp bê Barbie và thế giới Barbieland huyền kỳ.");
        movieRepository.save(m4);

        Movie m5 = new Movie();
        m5.setTitle("The Hunger Games");
        m5.setGenre(adventure);
        m5.setDirector("Francis Lawrence");
        m5.setActors("Jennifer Lawrence, Josh Hutcherson");
        m5.setDuration(165);
        m5.setReleaseDate(LocalDate.of(2024, 11, 22));
        m5.setPoster("https://images.unsplash.com/photo-1518676590629-3dcbd9c5a5c9?q=80&w=1000");
        m5.setDescription("Katniss tham gia trong các trò chơi sinh tử nguy hiểm.");
        movieRepository.save(m5);

        Movie m6 = new Movie();
        m6.setTitle("Dune: Part Two");
        m6.setGenre(scifi);
        m6.setDirector("Denis Villeneuve");
        m6.setActors("Timothée Chalamet, Zendaya");
        m6.setDuration(166);
        m6.setReleaseDate(LocalDate.of(2024, 2, 29));
        m6.setPoster("https://images.unsplash.com/photo-1518676590629-3dcbd9c5a5c9?q=80&w=1000");
        m6.setDescription("Paul tìm cách thay đổi vận mệnh của mình trong sa mạc Arrakis.");
        movieRepository.save(m6);

        Movie m7 = new Movie();
        m7.setTitle("The Conjuring");
        m7.setGenre(horror);
        m7.setDirector("James Wan");
        m7.setActors("Vera Farmiga, Patrick Wilson");
        m7.setDuration(112);
        m7.setReleaseDate(LocalDate.of(2024, 6, 7));
        m7.setPoster("https://images.unsplash.com/photo-1518676590629-3dcbd9c5a5c9?q=80&w=1000");
        m7.setDescription("Một cặp khảo sát hiện tượng siêu nhiên phải đối mặt với những lực ma quỷ.");
        movieRepository.save(m7);

        Movie m8 = new Movie();
        m8.setTitle("Titanic");
        m8.setGenre(romance);
        m8.setDirector("James Cameron");
        m8.setActors("Leonardo DiCaprio, Kate Winslet");
        m8.setDuration(194);
        m8.setReleaseDate(LocalDate.of(2024, 4, 13));
        m8.setPoster("https://images.unsplash.com/photo-1518676590629-3dcbd9c5a5c9?q=80&w=1000");
        m8.setDescription("Một tình yêu vượt qua các ranh giới giai cấp trên tàu Titanic huyền thoại.");
        movieRepository.save(m8);

        Movie m9 = new Movie();
        m9.setTitle("One Piece Film: Red");
        m9.setGenre(anime);
        m9.setDirector("Eiichiro Oda");
        m9.setActors("Voiced Cast");
        m9.setDuration(120);
        m9.setReleaseDate(LocalDate.of(2024, 3, 15));
        m9.setPoster("https://images.unsplash.com/photo-1518676590629-3dcbd9c5a5c9?q=80&w=1000");
        m9.setDescription("Phim anime về những cuộc phiêu lưu của hải tặc Luffy.");
        movieRepository.save(m9);

        Movie m10 = new Movie();
        m10.setTitle("Godzilla x Kong");
        m10.setGenre(action);
        m10.setDirector("Adam Wingard");
        m10.setActors("Rebecca Hall, Brian Tyree Henry");
        m10.setDuration(145);
        m10.setReleaseDate(LocalDate.of(2024, 3, 29));
        m10.setPoster("https://images.unsplash.com/photo-1518676590629-3dcbd9c5a5c9?q=80&w=1000");
        m10.setDescription("Hai quái vật huyền thoại đối đầu trong trận chiến tàn phá.");
        movieRepository.save(m10);

        Movie m11 = new Movie();
        m11.setTitle("Suzume");
        m11.setGenre(anime);
        m11.setDirector("Makoto Shinkai");
        m11.setActors("Voiced Cast");
        m11.setDuration(120);
        m11.setReleaseDate(LocalDate.of(2024, 1, 5));
        m11.setPoster("https://images.unsplash.com/photo-1518676590629-3dcbd9c5a5c9?q=80&w=1000");
        m11.setDescription("Một cô gái phải hạn chế thảm họa thảm khốc bằng cách chiếm đóng những cánh cửa bí ẩn.");
        movieRepository.save(m11);

        Movie m12 = new Movie();
        m12.setTitle("The Shining");
        m12.setGenre(horror);
        m12.setDirector("Stanley Kubrick");
        m12.setActors("Jack Nicholson, Shelley Duvall");
        m12.setDuration(146);
        m12.setReleaseDate(LocalDate.of(2024, 8, 23));
        m12.setPoster("https://images.unsplash.com/photo-1518676590629-3dcbd9c5a5c9?q=80&w=1000");
        m12.setDescription("Một gia đình bị mắc kẹt trong một khách sạn bị ma ám trong mùa đông.");
        movieRepository.save(m12);
    }

    // ============= USERS =============
    private void initializeUsers() {
        if (userRepository.count() > 0) {
            return;
        }

        // Admin User
        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setEmail("admin@cinemabooking.com");
        admin.setRole("ADMIN");
        admin.setFullName("Quản lý Hệ thống");
        admin.setPhoneNumber("0123456789");
        admin.setAddress("123 Đường Chính, TP. HCM");
        admin.setActive(true);
        admin.setCreatedAt(LocalDateTime.now());
        admin.setUpdatedAt(LocalDateTime.now());
        userRepository.save(admin);

        // Staff Users
        User staff1 = new User();
        staff1.setUsername("staff1");
        staff1.setPassword(passwordEncoder.encode("staff123"));
        staff1.setEmail("staff1@cinemabooking.com");
        staff1.setRole("STAFF");
        staff1.setFullName("Nguyễn Văn A");
        staff1.setPhoneNumber("0987654321");
        staff1.setAddress("456 Đường Phụ, TP. HCM");
        staff1.setActive(true);
        staff1.setCreatedAt(LocalDateTime.now());
        staff1.setUpdatedAt(LocalDateTime.now());
        userRepository.save(staff1);

        User staff2 = new User();
        staff2.setUsername("staff2");
        staff2.setPassword(passwordEncoder.encode("staff123"));
        staff2.setEmail("staff2@cinemabooking.com");
        staff2.setRole("STAFF");
        staff2.setFullName("Trần Thị B");
        staff2.setPhoneNumber("0912345678");
        staff2.setAddress("789 Đường Tứ, TP. HCM");
        staff2.setActive(true);
        staff2.setCreatedAt(LocalDateTime.now());
        staff2.setUpdatedAt(LocalDateTime.now());
        userRepository.save(staff2);

        User staff3 = new User();
        staff3.setUsername("staff3");
        staff3.setPassword(passwordEncoder.encode("staff123"));
        staff3.setEmail("staff3@cinemabooking.com");
        staff3.setRole("STAFF");
        staff3.setFullName("Phạm Văn C");
        staff3.setPhoneNumber("0933333333");
        staff3.setAddress("123 Đường Sáu, TP. HCM");
        staff3.setActive(true);
        staff3.setCreatedAt(LocalDateTime.now());
        staff3.setUpdatedAt(LocalDateTime.now());
        userRepository.save(staff3);

        // Regular Users
        User user1 = new User();
        user1.setUsername("user1");
        user1.setPassword(passwordEncoder.encode("user123"));
        user1.setEmail("user1@email.com");
        user1.setRole("USER");
        user1.setFullName("Lê Văn C");
        user1.setPhoneNumber("0901234567");
        user1.setAddress("321 Đường Năm, TP. HCM");
        user1.setActive(true);
        user1.setCreatedAt(LocalDateTime.now());
        user1.setUpdatedAt(LocalDateTime.now());
        userRepository.save(user1);

        User user2 = new User();
        user2.setUsername("user2");
        user2.setPassword(passwordEncoder.encode("user123"));
        user2.setEmail("user2@email.com");
        user2.setRole("USER");
        user2.setFullName("Phạm Thị D");
        user2.setPhoneNumber("0998765432");
        user2.setAddress("654 Đường Sáu, TP. HCM");
        user2.setActive(true);
        user2.setCreatedAt(LocalDateTime.now());
        user2.setUpdatedAt(LocalDateTime.now());
        userRepository.save(user2);

        User user3 = new User();
        user3.setUsername("user3");
        user3.setPassword(passwordEncoder.encode("user123"));
        user3.setEmail("user3@email.com");
        user3.setRole("USER");
        user3.setFullName("Hoàng Văn E");
        user3.setPhoneNumber("0945123456");
        user3.setAddress("987 Đường Ba, Hà Nội");
        user3.setActive(true);
        user3.setCreatedAt(LocalDateTime.now());
        user3.setUpdatedAt(LocalDateTime.now());
        userRepository.save(user3);

        User user4 = new User();
        user4.setUsername("user4");
        user4.setPassword(passwordEncoder.encode("user123"));
        user4.setEmail("user4@email.com");
        user4.setRole("USER");
        user4.setFullName("Đặng Thị F");
        user4.setPhoneNumber("0967890123");
        user4.setAddress("147 Đường Bốn, Đà Nẵng");
        user4.setActive(true);
        user4.setCreatedAt(LocalDateTime.now());
        user4.setUpdatedAt(LocalDateTime.now());
        userRepository.save(user4);

        User user5 = new User();
        user5.setUsername("user5");
        user5.setPassword(passwordEncoder.encode("user123"));
        user5.setEmail("user5@email.com");
        user5.setRole("USER");
        user5.setFullName("Vũ Thị G");
        user5.setPhoneNumber("0977777777");
        user5.setAddress("258 Đường Bảy, Hải Phòng");
        user5.setActive(true);
        user5.setCreatedAt(LocalDateTime.now());
        user5.setUpdatedAt(LocalDateTime.now());
        userRepository.save(user5);
    }

    // ============= SHOWTIMES =============
    private void initializeShowTimes() {
        if (showTimeRepository.count() > 0) {
            return;
        }

        List<Movie> allMovies = movieRepository.findAll();
        List<Room> allRooms = roomRepository.findAll();

        // Create showtimes for each movie
        for (int i = 0; i < allMovies.size(); i++) {
            Movie movie = allMovies.get(i);
            Room room = allRooms.get(i % allRooms.size());

            // Showtime 1: Morning
            ShowTime st1 = new ShowTime();
            st1.setMovie(movie);
            st1.setRoom(room);
            st1.setStartTime(LocalDateTime.of(2026, 5, 15, 9, 0));
            st1.setEndTime(LocalDateTime.of(2026, 5, 15, 11, 30));
            st1.setPrice(80000.0);
            st1.setAvailableSeats(room.getTotalSeats());
            st1.setStatus("SCHEDULED");
            st1.setCreatedAt(LocalDateTime.now());
            showTimeRepository.save(st1);

            // Showtime 2: Afternoon
            ShowTime st2 = new ShowTime();
            st2.setMovie(movie);
            st2.setRoom(allRooms.get((i + 1) % allRooms.size()));
            st2.setStartTime(LocalDateTime.of(2026, 5, 15, 14, 0));
            st2.setEndTime(LocalDateTime.of(2026, 5, 15, 16, 30));
            st2.setPrice(100000.0);
            st2.setAvailableSeats(allRooms.get((i + 1) % allRooms.size()).getTotalSeats());
            st2.setStatus("SCHEDULED");
            st2.setCreatedAt(LocalDateTime.now());
            showTimeRepository.save(st2);

            // Showtime 3: Evening
            ShowTime st3 = new ShowTime();
            st3.setMovie(movie);
            st3.setRoom(allRooms.get((i + 2) % allRooms.size()));
            st3.setStartTime(LocalDateTime.of(2026, 5, 15, 19, 0));
            st3.setEndTime(LocalDateTime.of(2026, 5, 15, 21, 30));
            st3.setPrice(120000.0);
            st3.setAvailableSeats(allRooms.get((i + 2) % allRooms.size()).getTotalSeats());
            st3.setStatus("SCHEDULED");
            st3.setCreatedAt(LocalDateTime.now());
            showTimeRepository.save(st3);
        }
    }

    // ============= SEATS =============
    private void initializeSeats() {
        if (seatRepository.count() > 0) {
            return;
        }

        List<ShowTime> allShowTimes = showTimeRepository.findAll();

        for (ShowTime showTime : allShowTimes) {
            int capacity = showTime.getRoom().getTotalSeats();
            int rows = (int) Math.ceil(Math.sqrt(capacity));
            int cols = (int) Math.ceil((double) capacity / rows);

            int seatCount = 0;
            for (int row = 0; row < rows && seatCount < capacity; row++) {
                char rowChar = (char) ('A' + row);
                for (int col = 1; col <= cols && seatCount < capacity; col++) {
                    Seat seat = new Seat();
                    seat.setShowTime(showTime);
                    seat.setSeatNumber(rowChar + String.valueOf(col));
                    // VIP seats in middle rows
                    if (row >= rows / 3 && row < (2 * rows) / 3 && col >= cols / 3 && col <= (2 * cols) / 3) {
                        seat.setSeatType("VIP");
                    } else {
                        seat.setSeatType("NORMAL");
                    }
                    seat.setStatus("AVAILABLE");
                    seatRepository.save(seat);
                    seatCount++;
                }
            }
        }
    }

    // ============= BOOKINGS =============
    private void initializeBookings() {
        if (bookingRepository.count() > 0) {
            return;
        }

        List<User> users = userRepository.findAll().stream()
                .filter(u -> "USER".equals(u.getRole()))
                .limit(3)
                .toList();

        List<ShowTime> showTimes = showTimeRepository.findAll().stream()
                .limit(3)
                .toList();

        int bookingIndex = 0;
        for (int i = 0; i < users.size() && i < showTimes.size(); i++) {
            User user = users.get(i);
            ShowTime showTime = showTimes.get(i);

            // Get available seats
            List<Seat> availableSeats = seatRepository.findAll().stream()
                    .filter(s -> s.getShowTime().getId().equals(showTime.getId()) &&
                            "AVAILABLE".equals(s.getStatus()))
                    .limit(3)
                    .toList();

            if (!availableSeats.isEmpty()) {
                Booking booking = new Booking();
                booking.setUser(user);
                booking.setShowTime(showTime);
                booking.setSeats(new ArrayList<>(availableSeats));
                booking.setTotalPrice(showTime.getPrice() * availableSeats.size());
                booking.setStatus("CONFIRMED");
                booking.setBookingTime(LocalDateTime.now().minusDays(bookingIndex));
                booking.setPaymentTime(LocalDateTime.now().minusDays(bookingIndex));
                booking.setPaymentMethod("CARD");
                booking.setTransactionId("TXN-" + System.currentTimeMillis() + "-" + i);
                bookingRepository.save(booking);

                // Mark seats as booked
                for (Seat seat : availableSeats) {
                    seat.setStatus("BOOKED");
                    seatRepository.save(seat);
                }

                // Update available seats count
                showTime.setAvailableSeats(showTime.getAvailableSeats() - availableSeats.size());
                showTimeRepository.save(showTime);

                bookingIndex++;
            }
        }
    }
}


