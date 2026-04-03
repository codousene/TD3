package sn.CodouSene.l2gl.app.model;

@FunctionalInterface
public interface CritereVehicule<T> {
    boolean tester(T t);
}
