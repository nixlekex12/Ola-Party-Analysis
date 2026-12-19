package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import net.ihago.room.api.relationchainrrec.DeeplinkInfo;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class DiscoverPeopleReq extends AndroidMessage<DiscoverPeopleReq, Builder> {
    public static final ProtoAdapter<DiscoverPeopleReq> ADAPTER = null;
    public static final Parcelable.Creator<DiscoverPeopleReq> CREATOR = null;
    public static final Integer DEFAULT_ACTION = null;
    public static final Integer DEFAULT_BBS_SOCIAL_DISCOVER = null;
    public static final String DEFAULT_CITY = "";
    public static final Integer DEFAULT_FRIENDS_REC_CHANGE = null;
    public static final Float DEFAULT_LAT = null;
    public static final Float DEFAULT_LNG = null;
    public static final String DEFAULT_NEW_FRIENDS_REC_CHANGE_KEY = "";
    public static final Long DEFAULT_NEW_FRIENDS_REC_CHANGE_VALUE = null;
    public static final Integer DEFAULT_PEOPLE_SUB_TAB_TYPE = null;
    public static final Integer DEFAULT_SOURCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer bbs_social_discover;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String city;

    @WireField(adapter = "net.ihago.room.api.relationchainrrec.DeeplinkInfo#ADAPTER", tag = 9)
    public final DeeplinkInfo deeplink;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer friends_rec_change;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 2)
    public final Float lat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 1)
    public final Float lng;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String new_friends_rec_change_key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long new_friends_rec_change_value;

    @WireField(adapter = "common.Page#ADAPTER", tag = 10)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer people_sub_tab_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer source;

    public static final class Builder extends Message.Builder<DiscoverPeopleReq, Builder> {
        public int action;
        public int bbs_social_discover;
        public String city;
        public DeeplinkInfo deeplink;
        public int friends_rec_change;
        public float lat;
        public float lng;
        public String new_friends_rec_change_key;
        public long new_friends_rec_change_value;
        public Page page;
        public int people_sub_tab_type;
        public int source;

        public Builder() {
        }

        public Builder action(Integer r1) {
            this.action = r1.intValue();
            return this;
        }

        public Builder bbs_social_discover(Integer r1) {
            this.bbs_social_discover = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DiscoverPeopleReq build() {
            return new DiscoverPeopleReq(Float.valueOf(this.lng), Float.valueOf(this.lat), Integer.valueOf(this.source), Integer.valueOf(this.bbs_social_discover), Integer.valueOf(this.action), Integer.valueOf(this.people_sub_tab_type), this.city, Integer.valueOf(this.friends_rec_change), this.deeplink, this.page, this.new_friends_rec_change_key, Long.valueOf(this.new_friends_rec_change_value), super.buildUnknownFields());
        }

        public Builder city(String r1) {
            this.city = r1;
            return this;
        }

        public Builder deeplink(DeeplinkInfo r1) {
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

        public Builder people_sub_tab_type(Integer r1) {
            this.people_sub_tab_type = r1.intValue();
            return this;
        }

        public Builder source(Integer r1) {
            this.source = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<DiscoverPeopleReq> r0 = ProtoAdapter.newMessageAdapter(DiscoverPeopleReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_LNG = r1;
        DEFAULT_LAT = r1;
        DEFAULT_SOURCE = 0;
        DEFAULT_BBS_SOCIAL_DISCOVER = 0;
        DEFAULT_ACTION = 0;
        DEFAULT_PEOPLE_SUB_TAB_TYPE = 0;
        DEFAULT_FRIENDS_REC_CHANGE = 0;
        DEFAULT_NEW_FRIENDS_REC_CHANGE_VALUE = 0L;
    }

    public DiscoverPeopleReq(Float r15, Float r16, Integer r17, Integer r18, Integer r19, Integer r20, String r21, Integer r22, DeeplinkInfo r23, Page r24, String r25, Long r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public DiscoverPeopleReq(Float r2, Float r3, Integer r4, Integer r5, Integer r6, Integer r7, String r8, Integer r9, DeeplinkInfo r10, Page r11, String r12, Long r13, ByteString r14) {
        super(ADAPTER, r14);
        this.lng = r2;
        this.lat = r3;
        this.source = r4;
        this.bbs_social_discover = r5;
        this.action = r6;
        this.people_sub_tab_type = r7;
        this.city = r8;
        this.friends_rec_change = r9;
        this.deeplink = r10;
        this.page = r11;
        this.new_friends_rec_change_key = r12;
        this.new_friends_rec_change_value = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DiscoverPeopleReq) == true) goto L8;
        return false;
    L8:
        DiscoverPeopleReq r6 = (DiscoverPeopleReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.lng, r6.lng) == false) goto L35;
        if (Internal.equals(this.lat, r6.lat) == false) goto L35;
        if (Internal.equals(this.source, r6.source) == false) goto L35;
        if (Internal.equals(this.bbs_social_discover, r6.bbs_social_discover) == false) goto L35;
        if (Internal.equals(this.action, r6.action) == false) goto L35;
        if (Internal.equals(this.people_sub_tab_type, r6.people_sub_tab_type) == false) goto L35;
        if (Internal.equals(this.city, r6.city) == false) goto L35;
        if (Internal.equals(this.friends_rec_change, r6.friends_rec_change) == false) goto L35;
        if (Internal.equals(this.deeplink, r6.deeplink) == false) goto L35;
        if (Internal.equals(this.page, r6.page) == false) goto L35;
        if (Internal.equals(this.new_friends_rec_change_key, r6.new_friends_rec_change_key) == false) goto L35;
        if (Internal.equals(this.new_friends_rec_change_value, r6.new_friends_rec_change_value) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        Float r2 = this.lng;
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
        Integer r9 = this.source;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.bbs_social_discover;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.action;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.people_sub_tab_type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.city;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.friends_rec_change;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        DeeplinkInfo r27 = this.deeplink;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Page r30 = this.page;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.new_friends_rec_change_key;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.new_friends_rec_change_value;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = r35 + r3;
        this.hashCode = r37;
        return r37;
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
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
    L53:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.lng = this.lng.floatValue();
        r0.lat = this.lat.floatValue();
        r0.source = this.source.intValue();
        r0.bbs_social_discover = this.bbs_social_discover.intValue();
        r0.action = this.action.intValue();
        r0.people_sub_tab_type = this.people_sub_tab_type.intValue();
        r0.city = this.city;
        r0.friends_rec_change = this.friends_rec_change.intValue();
        r0.deeplink = this.deeplink;
        r0.page = this.page;
        r0.new_friends_rec_change_key = this.new_friends_rec_change_key;
        r0.new_friends_rec_change_value = this.new_friends_rec_change_value.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
