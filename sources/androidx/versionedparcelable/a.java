package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
class a extends VersionedParcel {
    private final SparseIntArray d;
    private final Parcel e;
    private final int f;
    private final int g;
    private final String h;
    private int i;
    private int j;
    private int k;

    a(Parcel r9) {
        this(r9, r9.dataPosition(), r9.dataSize(), "", new androidx.collection.a(), new androidx.collection.a(), new androidx.collection.a());
    }

    private a(Parcel r1, int r2, int r3, String r4, androidx.collection.a<String, Method> r5, androidx.collection.a<String, Method> r6, androidx.collection.a<String, Class> r7) {
        super(r5, r6, r7);
        this.d = new SparseIntArray();
        this.i = -1;
        this.k = -1;
        this.e = r1;
        this.f = r2;
        this.g = r3;
        this.j = r2;
        this.h = r4;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void A(byte[] r3) {
        if (r3 == null) goto L4;
        this.e.writeInt(r3.length);
        this.e.writeByteArray(r3);
        return;
    L4:
        this.e.writeInt(-1);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected void C(CharSequence r3) {
        TextUtils.writeToParcel(r3, this.e, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void E(int r2) {
        this.e.writeInt(r2);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void G(Parcelable r3) {
        this.e.writeParcelable(r3, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void I(String r2) {
        this.e.writeString(r2);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a() {
        int r0 = this.i;
        if (r0 < 0) goto L6;
        int r1 = this.d.get(r0);
        int r2 = this.e.dataPosition();
        int r3 = r2 - r1;
        this.e.setDataPosition(r1);
        this.e.writeInt(r3);
        this.e.setDataPosition(r2);
        return;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected VersionedParcel b() {
        Parcel r1 = this.e;
        int r2 = r1.dataPosition();
        int r0 = this.j;
        if (r0 != this.f) goto L6;
        r0 = this.g;
    L6:
        return new a(r1, r2, r0, this.h + "  ", this.a, this.b, this.c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean g() {
        if (this.e.readInt() == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public byte[] i() {
        int r0 = this.e.readInt();
        if (r0 >= 0) goto L6;
        return null;
    L6:
        byte[] r1 = new byte[r0];
        this.e.readByteArray(r1);
        return r1;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean m(int r5) {
    L3:
        if (this.j >= this.g) goto L12;
        int r0 = this.k;
        if (r0 == r5) goto L6;
        if (String.valueOf(r0).compareTo(String.valueOf(r5)) > 0) goto L9;
        this.e.setDataPosition(this.j);
        int r1 = this.e.readInt();
        this.k = this.e.readInt();
        this.j += r1;
        goto L3
    L9:
        return false;
    L6:
        return true;
    L12:
        if (this.k == r5) goto L19;
        return false;
    L19:
        return true;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public int o() {
        return this.e.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public <T extends Parcelable> T q() {
        return (T) this.e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public String s() {
        return this.e.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void w(int r3) {
        a();
        this.i = r3;
        this.d.put(r3, this.e.dataPosition());
        E(0);
        E(r3);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void y(boolean r2) {
        this.e.writeInt(r2 ? 1 : 0);
    }
}
