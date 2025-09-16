package com.example.HosptialManagement.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "doctor_department")
@Getter
@Setter
public class DoctorDepartment implements Serializable {

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    // Use Lombok's @EqualsAndHashCode(callSuper = false) and @ToString(callSuper = false)
    // or manually implement equals() and hashCode() for composite keys.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DoctorDepartment that = (DoctorDepartment) o;
        return Objects.equals(doctor, that.doctor) && Objects.equals(department, that.department);
    }

    @Override
    public int hashCode() {
        return Objects.hash(doctor, department);
    }
}
