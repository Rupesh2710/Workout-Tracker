package com.rupesh.workout.user;

public record Address(
        String street,
        String suite,
        String city,
        String zipcode,
        Geo geo
) {

}
