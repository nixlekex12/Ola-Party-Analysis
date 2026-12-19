package net.ihago.base.srv.strategy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PullDiscoverUsersReq extends AndroidMessage<PullDiscoverUsersReq, Builder> {
    public static final ProtoAdapter<PullDiscoverUsersReq> ADAPTER = null;
    public static final Parcelable.Creator<PullDiscoverUsersReq> CREATOR = null;
    public static final Integer DEFAULT_FRIENDS_REC_CHANGE = null;
    public static final Float DEFAULT_LAT = null;
    public static final Float DEFAULT_LNG = null;
    public static final String DEFAULT_NEW_FRIENDS_REC_CHANGE_KEY = "";
    public static final Long DEFAULT_NEW_FRIENDS_REC_CHANGE_VALUE = null;
    public static final Integer DEFAULT_PARTYLIVE_AB = null;
    public static final Long DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.base.srv.strategy.Deeplink#ADAPTER", tag = 8)
    public final Deeplink deeplink;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer friends_rec_change;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 2)
    public final Float lat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 3)
    public final Float lng;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String new_friends_rec_change_key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long new_friends_rec_change_value;

    @WireField(adapter = "common.Page#ADAPTER", tag = 10)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer partylive_ab;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<PullDiscoverUsersReq, Builder> {
        public Deeplink deeplink;
        public int friends_rec_change;
        public float lat;
        public float lng;
        public String new_friends_rec_change_key;
        public long new_friends_rec_change_value;
        public Page page;
        public int partylive_ab;
        public long type;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullDiscoverUsersReq build() {
            return new PullDiscoverUsersReq(Long.valueOf(this.uid), Float.valueOf(this.lat), Float.valueOf(this.lng), Long.valueOf(this.type), Integer.valueOf(this.partylive_ab), this.deeplink, Integer.valueOf(this.friends_rec_change), this.page, this.new_friends_rec_change_key, Long.valueOf(this.new_friends_rec_change_value), super.buildUnknownFields());
        }

        public Builder deeplink(Deeplink r1) {
            this.deeplink = r1;
            return this;
        }

        public Builder friends_rec_change(Integer r1) {
            this.friends_rec_change = r1.intValue();
            return this;
        }

        public Builder lat(Float r1) {
            this.lat = r1.floatValue();
            return this;
        }

        public Builder lng(Float r1) {
            this.lng = r1.floatValue();
            return this;
        }

        public Builder new_friends_rec_change_key(String r1) {
            this.new_friends_rec_change_key = r1;
            return this;
        }

        public Builder new_friends_rec_change_value(Long r3) {
            this.new_friends_rec_change_value = r3.longValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder partylive_ab(Integer r1) {
            this.partylive_ab = r1.intValue();
            return this;
        }

        public Builder type(Long r3) {
            this.type = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PullDiscoverUsersReq> r0 = ProtoAdapter.newMessageAdapter(PullDiscoverUsersReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_LAT = r1;
        DEFAULT_LNG = r1;
        DEFAULT_TYPE = 0L;
        DEFAULT_PARTYLIVE_AB = 0;
        DEFAULT_FRIENDS_REC_CHANGE = 0;
        DEFAULT_NEW_FRIENDS_REC_CHANGE_VALUE = 0L;
    }

    public PullDiscoverUsersReq(Long r13, Float r14, Float r15, Long r16, Integer r17, Deeplink r18, Integer r19, Page r20, String r21, Long r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public PullDiscoverUsersReq(Long r2, Float r3, Float r4, Long r5, Integer r6, Deeplink r7, Integer r8, Page r9, String r10, Long r11, ByteString r12) {
        super(ADAPTER, r12);
        this.uid = r2;
        this.lat = r3;
        this.lng = r4;
        this.type = r5;
        this.partylive_ab = r6;
        this.deeplink = r7;
        this.friends_rec_change = r8;
        this.page = r9;
        this.new_friends_rec_change_key = r10;
        this.new_friends_rec_change_value = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullDiscoverUsersReq) == true) goto L8;
        return false;
    L8:
        PullDiscoverUsersReq r6 = (PullDiscoverUsersReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L31;
        if (Internal.equals(this.lat, r6.lat) == false) goto L31;
        if (Internal.equals(this.lng, r6.lng) == false) goto L31;
        if (Internal.equals(this.type, r6.type) == false) goto L31;
        if (Internal.equals(this.partylive_ab, r6.partylive_ab) == false) goto L31;
        if (Internal.equals(this.deeplink, r6.deeplink) == false) goto L31;
        if (Internal.equals(this.friends_rec_change, r6.friends_rec_change) == false) goto L31;
        if (Internal.equals(this.page, r6.page) == false) goto L31;
        if (Internal.equals(this.new_friends_rec_change_key, r6.new_friends_rec_change_key) == false) goto L31;
        if (Internal.equals(this.new_friends_rec_change_value, r6.new_friends_rec_change_value) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Float r6 = this.lat;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Float r9 = this.lng;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.partylive_ab;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Deeplink r18 = this.deeplink;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.friends_rec_change;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Page r24 = this.page;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.new_friends_rec_change_key;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.new_friends_rec_change_value;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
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
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.lat = this.lat.floatValue();
        r0.lng = this.lng.floatValue();
        r0.type = this.type.longValue();
        r0.partylive_ab = this.partylive_ab.intValue();
        r0.deeplink = this.deeplink;
        r0.friends_rec_change = this.friends_rec_change.intValue();
        r0.page = this.page;
        r0.new_friends_rec_change_key = this.new_friends_rec_change_key;
        r0.new_friends_rec_change_value = this.new_friends_rec_change_value.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
