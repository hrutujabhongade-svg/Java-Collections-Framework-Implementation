package collections;

public class ArrayList<E> implements ResizableArray<E> {

	Object[] ar;
	private int count = 0;

	ArrayList() {
		ar = new Object[ResizableArray.intialCap];
	}

	ArrayList(int initialCap) {
		if (initialCap >= 0) {
			ar = new Object[initialCap];
		}

	}

	public boolean add(E o) {
		if (count > (ResizableArray.loadFactor) * ar.length) {
			Object[] temp = new Object[ar.length * 2];
			for (int i = 0; i < count; i++) {
				temp[i] = ar[i];
			}
			ar = temp;

		}

		ar[count++] = o;
		return true;
	}

	public boolean add(int index, E o) {

		if (index >= 0 && index < count) {

			if (count > (ResizableArray.loadFactor) * ar.length) {
				Object[] temp = new Object[ar.length * 2];
				for (int i = 0; i < count; i++) {
					temp[i] = ar[i];
				}
				ar = temp;

			}

			for (int i = count; i > index; i--) {
				ar[i] = ar[i - 1];
			}

			ar[index] = o;
			count++;
			return true;
		} else {
			throw new ListIndexOutOfBoundsException();
		}

	}

	public boolean addAll(ResizableArray<E> ar) {

		if ((count + ar.size()) >= (ResizableArray.loadFactor) * this.ar.length) {
			Object[] temp = new Object[this.ar.length * 2];
			for (int i = 0; i < count; i++) {
				temp[i] = this.ar[i];
			}
			this.ar = temp;
		}

		for (int i = 0; i < ar.size(); i++) {

			this.ar[count] = ar.get(i);
			count++;
		}
		return true;
	}

	public boolean addAll(int index, ResizableArray<E> ar) {
		if (index >= 0 && index < count && ((ArrayList<E>) ar).count != 0) {

			ArrayList<E> list = (ArrayList<E>) ar;

			for (int i = 0; i < list.size(); i++) {
				this.add(index, list.get(i));
				index++;
			}
			return true;
		}
		return false;
	}

	public boolean remove(E o) {

		int index = indexOf(o);
		if (index == -1) {
			return false;
		}

		for (int i = index; i < count; i++) {
			ar[i] = ar[i + 1];
		}
		count--;
		return true;

	}

	public boolean remove(int index) {

		if (index >= 0 && index < count) {
			for (int i = index; i < count; i++) {
				ar[i] = ar[i + 1];
			}
			count--;
			return true;
		}

		return false;

	}

	public boolean removeAll(ResizableArray<E> ar) {
		ArrayList<E> list = (ArrayList<E>) ar;
		if (list.size() == 0) {
			return false;
		} else {
			for (int i = 0; i < list.size(); i++) {
				remove(list.get(i));
			}

			return true;
		}
	}

	public boolean retainAll(ResizableArray<E> ar) {
		if (ar != null && ((ArrayList<E>) ar).count != 0) {
			ArrayList<E> list = (ArrayList<E>) ar;
			ArrayList<E> a = new ArrayList<E>();

			for (int i = 0; i < list.size(); i++) {
				if (this.contains(list.get(i))) {
					a.add(list.get(i));
				}
			}
			this.ar = a.ar;
			this.count = a.count;
			return true;
		}
		return false;
	}

	public boolean containsAll(ResizableArray<E> ar) {

		if (ar != null && ((ArrayList<E>) ar).count != 0) {
			ArrayList<E> list = (ArrayList<E>) ar;

			for (int i = 0; i < list.size(); i++) {
				if (!this.contains(list.get(i))) {
					return false;
				}
			}
			return true;
		}
		return false;
	}

	public void clear() {
		for (int i = 0; i < count; i++) {
			ar[i] = 0;
		}
		count = 0;
	}

	public int indexOf(E o) {
		for (int i = 0; i < count; i++) {
			if (ar[i].equals(o)) {
				return i;
			}
		}
		return -1;
	}

	public int lastIndexOf(E o) {
		for (int i = count - 1; i >= 0; i--) {
			if (ar[i].equals(o)) {
				return i;
			}
		}
		return -1;
	}

	public boolean contains(E o) {

		return indexOf(o) != -1;
	}

	public int size() {
		return count;
	}

	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}

		ArrayList<?> other = (ArrayList<?>) o;

		if (this.size() != other.size()) {
			return false;
		}
		return false;
	}

	public boolean isEmpty() {
		return count == 0;
	}

	public E get(int index) {
		if (index >= 0 && index < count) {
			return (E) ar[index];
		}
		throw new IndexOutOfBoundsException();
	}

	public E[] toArray() {
		Object[] temp = new Object[count];
		for (int i = 0; i < count; i++) {
			temp[i] = ar[i];
		}
		return (E[]) temp;
	}

	public String toString() {
		String str = "[";
		for (int i = 0; i < count; i++) {
			if (i < count - 1) {
				str += ar[i] + ", ";
			} else {
				str += ar[i];
			}

		}
		str += "]";

		return str;

	}

	public String toString2() {
		String str = "[";
		int ct = 0;
		for (int i = 0; i < count; i++, ct++) {
			if (i < count - 1) {
				str += ct + ":[" + ar[i] + "]" + ", ";
			} else {
				str += ct + ":[" + ar[i] + "]";
			}

		}
		str += "]";

		return str;

	}

}
