@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class VoitureApplication {

    public static void main(String[] args) {
        SpringApplication.run(VoitureApplication.class, args);
    }

    @Bean
    CommandLineRunner initialiserBaseH2(
            VoitureRepository voitureRepository,
            ClientService clientService) {

        return args -> {

            Client c1 = clientService.clientById(2L);
            Client c2 = clientService.clientById(1L);

            voitureRepository.save(new Voiture(null, "Toyota", "A 25 333", "Corolla", 1L, c2));
            voitureRepository.save(new Voiture(null, "Renault", "B 6 3456", "Megane", 1L, c2));
            voitureRepository.save(new Voiture(null, "Peugeot", "A 55 4444", "301", 2L, c1));
        };
    }
}
