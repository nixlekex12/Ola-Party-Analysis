package com.duowan.sword.plugin;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@KeepNotProguard
public class Issue implements Parcelable {
    public static final Parcelable.Creator<Issue> CREATOR = null;
    private static final long serialVersionUID = 1;
    public Object compactData;
    private JSONObject content;
    private String desc;
    private String key;
    private String tag;
    private String type;
    private boolean uploadStat;

    class a implements Parcelable.Creator<Issue> {
        a() {
        }

        public Issue a(Parcel r2) {
            return new Issue(r2);
        }

        public Issue[] b(int r1) {
            return new Issue[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Issue createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Issue[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    protected Issue(Parcel r3) {
        boolean r0 = true;
        this.uploadStat = true;
        this.type = r3.readString();
        this.tag = r3.readString();
        this.desc = r3.readString();
        this.key = r3.readString();
        if (r3.readByte() != 0) goto L6;
        r0 = false;
    L6:
        this.uploadStat = r0;
        this.content = new JSONObject(r3.readString());     // Catch: Throwable -> L9
        return;
    }

    public Issue(String r2) {
        this.uploadStat = true;
        this.type = r2;
    }

    public static Issue newIssue(Plugin r1) {
        return new Issue(r1.getName());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public JSONObject getContent() {
        return this.content;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getKey() {
        return this.key;
    }

    public String getTag() {
        return this.tag;
    }

    public String getType() {
        return this.type;
    }

    public boolean isUploadStat() {
        return this.uploadStat;
    }

    public void readFromParcel(Parcel r2) {
        this.type = r2.readString();
        this.tag = r2.readString();
        this.desc = r2.readString();
        this.key = r2.readString();
        if (r2.readByte() == 0) goto L5;
        boolean r0 = true;
    L6:
        this.uploadStat = r0;
        this.content = new JSONObject(r2.readString());     // Catch: Throwable -> L9
        return;
    L12:
        return;
    L5:
        r0 = false;
        goto L6
    }

    public void setContent(JSONObject r1) {
        this.content = r1;
    }

    public void setDesc(String r1) {
        this.desc = r1;
    }

    public void setKey(String r1) {
        this.key = r1;
    }

    public void setTag(String r1) {
        this.tag = r1;
    }

    public void setUploadStat(boolean r1) {
        this.uploadStat = r1;
    }

    public String toString() {
        JSONObject r0 = this.content;
        if (r0 == null) goto L5;
        String r1 = r0.toString();
    L7:
        return String.format("Issue::type[%s];tag[%s];content[%s]", new Object[]{this.type, this.tag, r1});
    L5:
        r1 = "";
        goto L7
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.type);
        r1.writeString(this.tag);
        r1.writeString(this.desc);
        r1.writeString(this.key);
        r1.writeByte(this.uploadStat ? 1 : 0);
        r1.writeString(this.content.toString());
    }
}
