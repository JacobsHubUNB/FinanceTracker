package team13.fft.datastore;

import java.util.ArrayList;

public interface DataReader<E> {
	public abstract ArrayList<E> load();
}
