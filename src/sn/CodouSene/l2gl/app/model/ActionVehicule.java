package sn.CodouSene.l2gl.app.model;

@FunctionalInterface
public interface ActionVehicule<T> {
    void executer(T t);
}
