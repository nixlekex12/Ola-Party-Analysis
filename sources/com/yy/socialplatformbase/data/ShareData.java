package com.yy.socialplatformbase.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class ShareData implements Parcelable {
    public static final Parcelable.Creator<ShareData> CREATOR = null;
    private Map<String, Object> ext;
    private String gotoUrl;

    @Nullable
    private HagoShareData hagoShareData;
    private String imgPath;
    public boolean isSystemShare;

    @Nullable
    private BBSShareData mBBSShareData;
    public String systemSharePkgName;
    private String text;
    private String title;
    private int to;
    private int type;
    private String videoPath;

    class a implements Parcelable.Creator<ShareData> {
        a() {
        }

        public ShareData a(Parcel r2) {
            return new ShareData(r2);
        }

        public ShareData[] b(int r1) {
            return new ShareData[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ShareData createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ShareData[] newArray(int r1) {
            return b(r1);
        }
    }

    public static class b {
        private ShareData a;

        private b() {
            this.a = new ShareData(null);
        }

        /* synthetic */ b(a r1) {
            this();
        }

        private b(ShareData r3) {
            ShareData r0 = new ShareData(null);
            this.a = r0;
            ShareData.access$302(r0, ShareData.access$300(r3));
            ShareData.access$402(this.a, ShareData.access$400(r3));
            ShareData.access$502(this.a, ShareData.access$500(r3));
            ShareData.access$602(this.a, ShareData.access$600(r3));
            ShareData.access$702(this.a, ShareData.access$700(r3));
            ShareData.access$802(this.a, ShareData.access$800(r3));
            ShareData.access$902(this.a, ShareData.access$900(r3));
            ShareData r1 = this.a;
            r1.isSystemShare = r3.isSystemShare;
            r1.systemSharePkgName = r3.systemSharePkgName;
            ShareData.access$1002(r1, ShareData.access$1000(r3));
            ShareData.access$1102(this.a, ShareData.access$1100(r3));
        }

        /* synthetic */ b(ShareData r1, a r2) {
            this(r1);
        }

        public b a(@NonNull BBSShareData r2) {
            ShareData.access$1102(this.a, r2);
            return this;
        }

        public ShareData b() {
            return this.a;
        }

        public b c(String r2) {
            ShareData.access$802(this.a, r2);
            return this;
        }

        public b d(@NonNull HagoShareData r2) {
            ShareData.access$1002(this.a, r2);
            return this;
        }

        public b e(String r2) {
            ShareData.access$602(this.a, r2);
            return this;
        }

        public b f(@Nullable Map<String, Object> r2) {
            ShareData.access$1202(this.a, r2);
            return this;
        }

        public b g(boolean r2) {
            this.a.isSystemShare = r2;
            return this;
        }

        public b h(String r2) {
            ShareData.access$902(this.a, r2);
            return this;
        }

        public b i(String r2) {
            ShareData.access$502(this.a, r2);
            return this;
        }

        public b j(int r2) {
            ShareData.access$302(this.a, r2);
            return this;
        }

        public b k(int r2) {
            ShareData.access$402(this.a, r2);
            return this;
        }

        public b l(String r2) {
            ShareData.access$702(this.a, r2);
            return this;
        }
    }

    static {
        CREATOR = new a();
    }

    private ShareData() {
        this.to = 1;
    }

    protected ShareData(Parcel r3) {
        boolean r0 = true;
        this.to = 1;
        this.type = r3.readInt();
        this.to = r3.readInt();
        this.title = r3.readString();
        this.imgPath = r3.readString();
        this.videoPath = r3.readString();
        this.gotoUrl = r3.readString();
        this.text = r3.readString();
        if (r3.readByte() != 0) goto L6;
        r0 = false;
    L6:
        this.isSystemShare = r0;
        this.systemSharePkgName = r3.readString();
        HashMap r1 = new HashMap();
        this.ext = r1;
        r3.readMap(r1, HashMap.class.getClassLoader());
        this.hagoShareData = (HagoShareData) r3.readParcelable(HagoShareData.class.getClassLoader());
        this.mBBSShareData = (BBSShareData) r3.readParcelable(BBSShareData.class.getClassLoader());
    }

    /* synthetic */ ShareData(a r1) {
        this();
    }

    static /* synthetic */ HagoShareData access$1000(ShareData r0) {
        return r0.hagoShareData;
    }

    static /* synthetic */ HagoShareData access$1002(ShareData r0, HagoShareData r1) {
        r0.hagoShareData = r1;
        return r1;
    }

    static /* synthetic */ BBSShareData access$1100(ShareData r0) {
        return r0.mBBSShareData;
    }

    static /* synthetic */ BBSShareData access$1102(ShareData r0, BBSShareData r1) {
        r0.mBBSShareData = r1;
        return r1;
    }

    static /* synthetic */ Map access$1202(ShareData r0, Map r1) {
        r0.ext = r1;
        return r1;
    }

    static /* synthetic */ int access$300(ShareData r0) {
        return r0.to;
    }

    static /* synthetic */ int access$302(ShareData r0, int r1) {
        r0.to = r1;
        return r1;
    }

    static /* synthetic */ int access$400(ShareData r0) {
        return r0.type;
    }

    static /* synthetic */ int access$402(ShareData r0, int r1) {
        r0.type = r1;
        return r1;
    }

    static /* synthetic */ String access$500(ShareData r0) {
        return r0.title;
    }

    static /* synthetic */ String access$502(ShareData r0, String r1) {
        r0.title = r1;
        return r1;
    }

    static /* synthetic */ String access$600(ShareData r0) {
        return r0.imgPath;
    }

    static /* synthetic */ String access$602(ShareData r0, String r1) {
        r0.imgPath = r1;
        return r1;
    }

    static /* synthetic */ String access$700(ShareData r0) {
        return r0.videoPath;
    }

    static /* synthetic */ String access$702(ShareData r0, String r1) {
        r0.videoPath = r1;
        return r1;
    }

    static /* synthetic */ String access$800(ShareData r0) {
        return r0.gotoUrl;
    }

    static /* synthetic */ String access$802(ShareData r0, String r1) {
        r0.gotoUrl = r1;
        return r1;
    }

    static /* synthetic */ String access$900(ShareData r0) {
        return r0.text;
    }

    static /* synthetic */ String access$902(ShareData r0, String r1) {
        r0.text = r1;
        return r1;
    }

    public static b builder() {
        return new b(null);
    }

    public static b builder(ShareData r2) {
        return new b(r2, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BBSShareData getBBSShareData() {
        return this.mBBSShareData;
    }

    @Nullable
    public Map<String, Object> getExtMap() {
        return this.ext;
    }

    public String getGotoUrl() {
        return this.gotoUrl;
    }

    @Nullable
    public HagoShareData getHagoShareData() {
        return this.hagoShareData;
    }

    public String getImgPath() {
        return this.imgPath;
    }

    public String getText() {
        return this.text;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTo() {
        return this.to;
    }

    public int getType() {
        return this.type;
    }

    public String getVideoPath() {
        return this.videoPath;
    }

    public String toString() {
        return "ShareData{type=" + this.type + ", to=" + this.to + ", imgPath=" + this.imgPath + ", audioPath=" + this.videoPath + ", gotoUrl=" + this.gotoUrl + ", text=" + this.text + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r2, int r3) {
        r2.writeInt(this.type);
        r2.writeInt(this.to);
        r2.writeString(this.title);
        r2.writeString(this.imgPath);
        r2.writeString(this.videoPath);
        r2.writeString(this.gotoUrl);
        r2.writeString(this.text);
        r2.writeByte(this.isSystemShare ? 1 : 0);
        r2.writeString(this.systemSharePkgName);
        r2.writeMap(this.ext);
        r2.writeParcelable(this.hagoShareData, r3);
        r2.writeParcelable(this.mBBSShareData, r3);
    }
}
