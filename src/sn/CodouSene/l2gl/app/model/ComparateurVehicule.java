package sn.CodouSene.l2gl.app.model;

@FunctionalInterface
public interface ComparateurVehicule<T> {
    int comparer(T t1, T t2);
}
