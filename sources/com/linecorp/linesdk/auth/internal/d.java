package com.linecorp.linesdk.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.linecorp.linesdk.a.f;

/* JADX INFO: loaded from: classes4.dex */
final class d implements Parcelable {
    public static final Parcelable.Creator<d> CREATOR = null;

    @Nullable
    f a;

    @Nullable
    String b;

    @Nullable
    String c;
    int d;

    static final enum a extends Enum<a> {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 3;
        public static final int d = 4;
        private static final /* synthetic */ int[] e = null;

        static {
            e = new int[]{1, 2, 3, 4};
        }

        public static int[] a() {
            return (int[]) e.clone();
        }
    }

    static class b implements Parcelable.Creator<d> {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ d createFromParcel(Parcel r3) {
            return new d(r3, 0);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ d[] newArray(int r1) {
            return new d[r1];
        }
    }

    static {
        CREATOR = new b();
    }

    d() {
        this.d = a.a;
    }

    private d(Parcel r4) {
        this.d = a.a;
        String r0 = r4.readString();
        String r1 = r4.readString();
        if (TextUtils.isEmpty(r0) == false) goto L5;
    L8:
        f r2 = null;
    L9:
        this.a = r2;
        this.b = r4.readString();
        this.d = a.a()[r4.readByte()];
        this.c = r4.readString();
        return;
    L5:
        if (TextUtils.isEmpty(r1) == true) goto L8;
        r2 = new f(r0, r1);
        goto L9
    }

    /* synthetic */ d(Parcel r1, byte r2) {
        this(r1);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        f r4 = this.a;
        String r0 = null;
        if (r4 != null) goto L5;
        String r5 = null;
    L6:
        r2.writeString(r5);
        f r6 = this.a;
        if (r6 == null) goto L10;
        r0 = r6.b;
    L10:
        r2.writeString(r0);
        r2.writeString(this.b);
        r2.writeByte((byte) (this.d - 1));
        r2.writeString(this.c);
        return;
    L5:
        r5 = r4.a;
        goto L6
    }
}
