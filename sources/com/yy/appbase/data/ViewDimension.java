package com.yy.appbase.data;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class ViewDimension implements Parcelable {
    public static final Parcelable.Creator<ViewDimension> CREATOR = null;
    public int height;
    public int[] location;
    public int width;

    class a implements Parcelable.Creator<ViewDimension> {
        a() {
        }

        public ViewDimension a(Parcel r2) {
            return new ViewDimension(r2);
        }

        public ViewDimension[] b(int r1) {
            return new ViewDimension[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ViewDimension createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ViewDimension[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    protected ViewDimension(Parcel r2) {
        this.location = new int[2];
        this.location = r2.createIntArray();
        this.width = r2.readInt();
        this.height = r2.readInt();
    }

    public ViewDimension(View r2) {
        int[] r0 = new int[2];
        this.location = r0;
        if (r2 == null) goto L6;
        r2.getLocationOnScreen(r0);
        this.width = r2.getMeasuredWidth();
        this.height = r2.getMeasuredHeight();
        return;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeIntArray(this.location);
        r1.writeInt(this.width);
        r1.writeInt(this.height);
    }
}
