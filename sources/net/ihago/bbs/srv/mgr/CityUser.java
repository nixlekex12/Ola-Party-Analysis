package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class CityUser extends AndroidMessage<CityUser, Builder> {
    public static final ProtoAdapter<CityUser> ADAPTER = null;
    public static final Parcelable.Creator<CityUser> CREATOR = null;
    public static final Float DEFAULT_ACTUAL_DISTANCE = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_DISTANCE = "";
    public static final Boolean DEFAULT_ONLINE = null;
    public static final Boolean DEFAULT_ON_MIC = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 7)
    public final Float actual_distance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.AlbumInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<AlbumInfo> album;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String distance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean on_mic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean online;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo user;

    public static final class Builder extends Message.Builder<CityUser, Builder> {
        public float actual_distance;
        public List<AlbumInfo> album;
        public String cid;
        public String distance;
        public boolean on_mic;
        public boolean online;
        public UserInfo user;

        public Builder() {
            this.album = Internal.newMutableList();
        }

        public Builder actual_distance(Float r1) {
            this.actual_distance = r1.floatValue();
            return this;
        }

        public Builder album(List<AlbumInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.album = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CityUser build() {
            return new CityUser(this.user, this.distance, Boolean.valueOf(this.online), Boolean.valueOf(this.on_mic), this.cid, this.album, Float.valueOf(this.actual_distance), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder distance(String r1) {
            this.distance = r1;
            return this;
        }

        public Builder on_mic(Boolean r1) {
            this.on_mic = r1.booleanValue();
            return this;
        }

        public Builder online(Boolean r1) {
            this.online = r1.booleanValue();
            return this;
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CityUser> r0 = ProtoAdapter.newMessageAdapter(CityUser.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ONLINE = r1;
        DEFAULT_ON_MIC = r1;
        DEFAULT_ACTUAL_DISTANCE = Float.valueOf(0.0f);
    }

    public CityUser(UserInfo r10, String r11, Boolean r12, Boolean r13, String r14, List<AlbumInfo> r15, Float r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public CityUser(UserInfo r2, String r3, Boolean r4, Boolean r5, String r6, List<AlbumInfo> r7, Float r8, ByteString r9) {
        super(ADAPTER, r9);
        this.user = r2;
        this.distance = r3;
        this.online = r4;
        this.on_mic = r5;
        this.cid = r6;
        this.album = Internal.immutableCopyOf("album", r7);
        this.actual_distance = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CityUser) == true) goto L8;
        return false;
    L8:
        CityUser r6 = (CityUser) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.user, r6.user) == false) goto L25;
        if (Internal.equals(this.distance, r6.distance) == false) goto L25;
        if (Internal.equals(this.online, r6.online) == false) goto L25;
        if (Internal.equals(this.on_mic, r6.on_mic) == false) goto L25;
        if (Internal.equals(this.cid, r6.cid) == false) goto L25;
        if (this.album.equals(r6.album) == false) goto L25;
        if (Internal.equals(this.actual_distance, r6.actual_distance) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.distance;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.online;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.on_mic;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.cid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.album.hashCode()) * 37;
        Float r18 = this.actual_distance;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.user = this.user;
        r0.distance = this.distance;
        r0.online = this.online.booleanValue();
        r0.on_mic = this.on_mic.booleanValue();
        r0.cid = this.cid;
        r0.album = Internal.copyOf(this.album);
        r0.actual_distance = this.actual_distance.floatValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
