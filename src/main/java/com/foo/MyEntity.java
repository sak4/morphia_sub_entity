package com.foo;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;

import java.util.Objects;
import java.util.UUID;

@Entity
public class MyEntity {
    @Id
    private String id = UUID.randomUUID().toString();
    private String name;
    private Address address;

    public MyEntity(final String name, final Address address) {
        this.name = name;
        this.address = address;
    }

    public MyEntity() {
    }

    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof MyEntity)) return false;
        final MyEntity myEntity = (MyEntity) o;
        return Objects.equals(id, myEntity.id) && Objects.equals(name, myEntity.name) && Objects.equals(address, myEntity.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, address);
    }
}
