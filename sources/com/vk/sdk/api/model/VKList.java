package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.vk.sdk.api.model.VKApiModel;
import com.vk.sdk.api.model.a;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKList<T extends VKApiModel & Parcelable & com.vk.sdk.api.model.a> extends VKApiModel implements List<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static Parcelable.Creator<VKList> CREATOR;
    private int count;
    private ArrayList<T> items;

    static class a implements Parcelable.Creator<VKList> {
        a() {
        }

        public VKList a(Parcel r2) {
            return new VKList(r2);
        }

        public VKList[] b(int r1) {
            return new VKList[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKList createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKList[] newArray(int r1) {
            return b(r1);
        }
    }

    public interface b<D> {
        D a(JSONObject r1) throws Exception;
    }

    public static final class c<D extends VKApiModel> implements b<D> {
        private final Class<? extends D> a;

        public c(Class<? extends D> r1) {
            this.a = r1;
        }

        @Override // com.vk.sdk.api.model.VKList.b
        public /* bridge */ /* synthetic */ Object a(JSONObject r1) throws Exception {
            return b(r1);
        }

        public D b(JSONObject r6) throws Exception {
            Constructor<? extends D> r0 = this.a.getConstructor(new Class[]{JSONObject.class});     // Catch: Exception -> L8
            if (r0 == null) goto L7;
            return r0.newInstance(new Object[]{r6});
        L7:
            return (D) this.a.newInstance().parse(r6);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKList() {
        this.items = new ArrayList();
        this.count = -1;
    }

    public VKList(Parcel r5) {
        this.items = new ArrayList();
        this.count = -1;
        int r0 = r5.readInt();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.items.add((T) ((VKApiModel) r5.readParcelable(getClass().getClassLoader())));
        r1 = r1 + 1;
        goto L3
    L5:
        this.count = r5.readInt();
    }

    public VKList(List<? extends T> r2) {
        this.items = new ArrayList();
        this.count = -1;
        this.items = new ArrayList(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VKList(JSONArray r2, b<T> r3) {
        this.items = new ArrayList();
        this.count = -1;
        fill(r2, r3);
    }

    public VKList(JSONArray r2, Class<? extends T> r3) {
        this.items = new ArrayList();
        this.count = -1;
        fill(r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VKList(JSONObject r2, b<T> r3) {
        this.items = new ArrayList();
        this.count = -1;
        fill(r2, r3);
    }

    public VKList(JSONObject r2, Class<? extends T> r3) {
        this.items = new ArrayList();
        this.count = -1;
        fill(r2, r3);
    }

    public void add(int r2, T r3) {
        this.items.add(r2, r3);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int r1, Object r2) {
        add(r1, (VKApiModel) r2);
    }

    public boolean add(T r2) {
        return this.items.add(r2);
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object r1) {
        return add((VKApiModel) r1);
    }

    public void addAfter(int r4, T r5) {
        int r0 = size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L15;
        if (((com.vk.sdk.api.model.a) get(r1)).getId() > r4) goto L10;
        if (r1 == (r0 - 1)) goto L10;
        r1 = r1 + 1;
    L10:
        add(r1 + 1, r5);
        return;
    }

    @Override // java.util.List
    public boolean addAll(int r2, @NonNull Collection<? extends T> r3) {
        return this.items.addAll(r2, r3);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(@NonNull Collection<? extends T> r2) {
        return this.items.addAll(r2);
    }

    public void addBefore(int r4, T r5) {
        int r0 = size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L15;
        if (((com.vk.sdk.api.model.a) get(r1)).getId() > r4) goto L10;
        if (r1 == (r0 - 1)) goto L10;
        r1 = r1 + 1;
    L10:
        add(r1, r5);
        return;
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.items.clear();
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object r2) {
        return this.items.contains(r2);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(@NonNull Collection<?> r2) {
        return this.items.containsAll(r2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object r3) {
        if (getClass().equals(r3.getClass()) == true) goto L5;
    L7:
        return false;
    L5:
        if (this.items.equals(r3) == false) goto L7;
        return true;
    }

    public void fill(JSONArray r4, b<? extends T> r5) {
        if (r4 == null) goto L10;
        int r0 = 0;
    L5:
        if (r0 >= r4.length()) goto L17;
        T r1 = r5.a(r4.getJSONObject(r0));     // Catch: Exception -> L11
        if (r1 == null) goto L9;
        this.items.add(r1);     // Catch: Exception -> L11
    L9:
        r0 = r0 + 1;
        goto L5
    L17:
        return;
    }

    public void fill(JSONArray r2, Class<? extends T> r3) {
        fill(r2, new c(r3));
    }

    public void fill(JSONObject r2, b<? extends T> r3) {
        if (r2 == null) goto L5;
        fill(r2.optJSONArray("items"), r3);
        this.count = r2.optInt("count", this.count);
        return;
    }

    public void fill(JSONObject r3, Class<? extends T> r4) {
        if (r3.has("response") == false) goto L8;
        JSONArray r1 = r3.optJSONArray("response");
        if (r1 == null) goto L7;
        fill(r1, r4);
        return;
    L7:
        fill(r3.optJSONObject("response"), r4);
        return;
    L8:
        fill(r3, new c(r4));
    }

    @Override // java.util.List
    public T get(int r2) {
        return this.items.get(r2);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Object get(int r1) {
        return get(r1);
    }

    public T getById(int r4) {
        Iterator<T> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        T r1 = r0.next();
        if (r1.getId() != r4) goto L4;
        return r1;
    L8:
        return null;
    }

    public int getCount() {
        int r0 = this.count;
        if (r0 == (-1)) goto L6;
        return r0;
    L6:
        return size();
    }

    @Override // java.util.List
    public int indexOf(Object r2) {
        return this.items.indexOf(r2);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.items.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    @NonNull
    public Iterator<T> iterator() {
        return this.items.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object r2) {
        return this.items.lastIndexOf(r2);
    }

    @Override // java.util.List
    public ListIterator<T> listIterator() {
        return this.items.listIterator();
    }

    @Override // java.util.List
    @NonNull
    public ListIterator<T> listIterator(int r2) {
        return this.items.listIterator(r2);
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public VKApiModel parse(JSONObject r2) throws JSONException {
        throw new JSONException("Operation is not supported while class is generic");
    }

    @Override // java.util.List
    public T remove(int r2) {
        return this.items.remove(r2);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Object remove(int r1) {
        return remove(r1);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object r2) {
        return this.items.remove(r2);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(@NonNull Collection<?> r2) {
        return this.items.removeAll(r2);
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(@NonNull Collection<?> r2) {
        return this.items.retainAll(r2);
    }

    public VKList<T> search(String r5) {
        VKList<T> r0 = new VKList();
        Pattern r6 = Pattern.compile("(?i).*\\b" + r5 + ".*");
        Iterator<T> r1 = iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        T r2 = r1.next();
        if (r6.matcher(r2.toString()).find() == false) goto L4;
        r0.add(r2);
        goto L4
    L8:
        return r0;
    }

    public T set(int r2, T r3) {
        return this.items.set(r2, r3);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Object set(int r1, Object r2) {
        return set(r1, (VKApiModel) r2);
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.items.size();
    }

    @Override // java.util.List
    @NonNull
    public List<T> subList(int r2, int r3) {
        return this.items.subList(r2, r3);
    }

    @Override // java.util.List, java.util.Collection
    @NonNull
    public Object[] toArray() {
        return this.items.toArray();
    }

    @Override // java.util.List, java.util.Collection
    @NonNull
    public <T1> T1[] toArray(@NonNull T1[] r2) {
        return (T1[]) this.items.toArray(r2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.items.size());
        Iterator<T> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r3.writeParcelable(r0.next(), r4);
        goto L4
    L6:
        r3.writeInt(this.count);
    }
}
