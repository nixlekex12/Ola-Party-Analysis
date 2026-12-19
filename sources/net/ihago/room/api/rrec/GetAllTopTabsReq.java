package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetAllTopTabsReq extends AndroidMessage<GetAllTopTabsReq, Builder> {
    public static final ProtoAdapter<GetAllTopTabsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetAllTopTabsReq> CREATOR = null;
    public static final Boolean DEFAULT_FIRST_ENTER_CHANNEL_LIST = null;
    public static final Long DEFAULT_FIRUSETIME = null;
    public static final Long DEFAULT_LAST_LIVE_ACTIVE_TIME = null;
    public static final Long DEFAULT_LAST_PARTY_ACTIVE_TIME = null;
    public static final String DEFAULT_RAW_DEEP_LINK = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long firUseTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean first_enter_channel_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long last_live_active_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long last_party_active_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String raw_deep_link;

    public static final class Builder extends Message.Builder<GetAllTopTabsReq, Builder> {
        public long firUseTime;
        public boolean first_enter_channel_list;
        public long last_live_active_time;
        public long last_party_active_time;
        public String raw_deep_link;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAllTopTabsReq build() {
            return new GetAllTopTabsReq(Long.valueOf(this.firUseTime), Boolean.valueOf(this.first_enter_channel_list), Long.valueOf(this.last_party_active_time), Long.valueOf(this.last_live_active_time), this.raw_deep_link, super.buildUnknownFields());
        }

        public Builder firUseTime(Long r3) {
            this.firUseTime = r3.longValue();
            return this;
        }

        public Builder first_enter_channel_list(Boolean r1) {
            this.first_enter_channel_list = r1.booleanValue();
            return this;
        }

        public Builder last_live_active_time(Long r3) {
            this.last_live_active_time = r3.longValue();
            return this;
        }

        public Builder last_party_active_time(Long r3) {
            this.last_party_active_time = r3.longValue();
            return this;
        }

        public Builder raw_deep_link(String r1) {
            this.raw_deep_link = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetAllTopTabsReq> r0 = ProtoAdapter.newMessageAdapter(GetAllTopTabsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FIRUSETIME = 0L;
        DEFAULT_FIRST_ENTER_CHANNEL_LIST = Boolean.FALSE;
        DEFAULT_LAST_PARTY_ACTIVE_TIME = 0L;
        DEFAULT_LAST_LIVE_ACTIVE_TIME = 0L;
    }

    public GetAllTopTabsReq(Long r8, Boolean r9, Long r10, Long r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetAllTopTabsReq(Long r2, Boolean r3, Long r4, Long r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.firUseTime = r2;
        this.first_enter_channel_list = r3;
        this.last_party_active_time = r4;
        this.last_live_active_time = r5;
        this.raw_deep_link = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAllTopTabsReq) == true) goto L8;
        return false;
    L8:
        GetAllTopTabsReq r6 = (GetAllTopTabsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.firUseTime, r6.firUseTime) == false) goto L21;
        if (Internal.equals(this.first_enter_channel_list, r6.first_enter_channel_list) == false) goto L21;
        if (Internal.equals(this.last_party_active_time, r6.last_party_active_time) == false) goto L21;
        if (Internal.equals(this.last_live_active_time, r6.last_live_active_time) == false) goto L21;
        if (Internal.equals(this.raw_deep_link, r6.raw_deep_link) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.firUseTime;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.first_enter_channel_list;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.last_party_active_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.last_live_active_time;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.raw_deep_link;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.firUseTime = this.firUseTime.longValue();
        r0.first_enter_channel_list = this.first_enter_channel_list.booleanValue();
        r0.last_party_active_time = this.last_party_active_time.longValue();
        r0.last_live_active_time = this.last_live_active_time.longValue();
        r0.raw_deep_link = this.raw_deep_link;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
