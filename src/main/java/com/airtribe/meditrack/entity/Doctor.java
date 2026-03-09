package main.java.com.airtribe.meditrack.entity;


import main.java.com.airtribe.meditrack.enums.Specialization;

public class Doctor extends Person {

    private final Specialization specialization;
    private double consultationFee;

    public Doctor(String id,
                  String name,
                  int age,
                  Specialization specialization,
                  double consultationFee) {

        super(id, name, age);

        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    public Specialization getSpecialization() {
        return specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", specialization=" + specialization +
                ", consultationFee=" + consultationFee +
                '}';
    }
}