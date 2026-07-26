package it.uniroma3.footballtournament.dto;


public class TeamSearchDTO {


    private Long id;

    private String name;

    private String city;

    private Integer foundationYear;



    public TeamSearchDTO(
            Long id,
            String name,
            String city,
            Integer foundationYear) {

        this.id = id;
        this.name = name;
        this.city = city;
        this.foundationYear = foundationYear;

    }



    public Long getId() {
        return id;
    }


    public String getName() {
        return name;
    }


    public String getCity() {
        return city;
    }


    public Integer getFoundationYear() {
        return foundationYear;
    }

}