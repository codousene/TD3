package sn.CodouSene.l2gl.app.model;

@FunctionalInterface
public interface TransformateurVehicule<T, R> {
    R transformer(T t);
}
