package com.yy.hiyo.game.base.gamemode;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import net.ihago.rec.srv.home.CommonLabel;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class GameLabel implements Parcelable {
    public static final Parcelable.Creator<GameLabel> CREATOR = null;

    @SerializedName("bgUrl")
    public String bgUrl;

    @SerializedName("text")
    public String text;

    @SerializedName("textColor")
    public String textColor;

    static {
        CREATOR = new AnonymousClass1();
    }

    public GameLabel() {
    }

    protected GameLabel(Parcel r2) {
        this.textColor = r2.readString();
        this.text = r2.readString();
        this.bgUrl = r2.readString();
    }

    public static GameLabel from(CommonLabel r2) {
        GameLabel r0 = new GameLabel();
        r0.bgUrl = r2.BgURL;
        r0.text = r2.Text;
        r0.textColor = r2.TextColor;
        return r0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isLebalValid() {
        if (TextUtils.isEmpty(this.textColor) == true) goto L5;
    L10:
        return true;
    L5:
        if (TextUtils.isEmpty(this.text) == false) goto L10;
        if (TextUtils.isEmpty(this.bgUrl) == false) goto L10;
        return false;
    }

    public String toString() {
        return "GameLabel{textColor='" + this.textColor + "', text='" + this.text + "', bgUrl='" + this.bgUrl + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.textColor);
        r1.writeString(this.text);
        r1.writeString(this.bgUrl);
    }
}
