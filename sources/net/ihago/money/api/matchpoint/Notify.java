package net.ihago.money.api.matchpoint;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Notify extends AndroidMessage<Notify, Builder> {
    public static final ProtoAdapter<Notify> ADAPTER = null;
    public static final Parcelable.Creator<Notify> CREATOR = null;
    public static final Integer DEFAULT_MATCH_POINT_STATUS = null;
    public static final Integer DEFAULT_NOTIFY_TYPE = null;
    public static final String DEFAULT_PACKET_ICON_URL = "";
    public static final String DEFAULT_PK_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer match_point_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer notify_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String packet_icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final String pk_id;

    @WireField(adapter = "net.ihago.money.api.matchpoint.RainNotify#ADAPTER", tag = 10)
    public final RainNotify rain_notify;

    public static final class Builder extends Message.Builder<Notify, Builder> {
        public Header header;
        public int match_point_status;
        public int notify_type;
        public String packet_icon_url;
        public String pk_id;
        public RainNotify rain_notify;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Notify build() {
            return new Notify(this.header, Integer.valueOf(this.notify_type), this.rain_notify, Integer.valueOf(this.match_point_status), this.packet_icon_url, this.pk_id, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder match_point_status(Integer r1) {
            this.match_point_status = r1.intValue();
            return this;
        }

        public Builder notify_type(Integer r1) {
            this.notify_type = r1.intValue();
            return this;
        }

        public Builder packet_icon_url(String r1) {
            this.packet_icon_url = r1;
            return this;
        }

        public Builder pk_id(String r1) {
            this.pk_id = r1;
            return this;
        }

        public Builder rain_notify(RainNotify r1) {
            this.rain_notify = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Notify> r0 = ProtoAdapter.newMessageAdapter(Notify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NOTIFY_TYPE = 0;
        DEFAULT_MATCH_POINT_STATUS = 0;
    }

    public Notify(Header r9, Integer r10, RainNotify r11, Integer r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public Notify(Header r2, Integer r3, RainNotify r4, Integer r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.header = r2;
        this.notify_type = r3;
        this.rain_notify = r4;
        this.match_point_status = r5;
        this.packet_icon_url = r6;
        this.pk_id = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Notify) == true) goto L8;
        return false;
    L8:
        Notify r6 = (Notify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L23;
        if (Internal.equals(this.notify_type, r6.notify_type) == false) goto L23;
        if (Internal.equals(this.rain_notify, r6.rain_notify) == false) goto L23;
        if (Internal.equals(this.match_point_status, r6.match_point_status) == false) goto L23;
        if (Internal.equals(this.packet_icon_url, r6.packet_icon_url) == false) goto L23;
        if (Internal.equals(this.pk_id, r6.pk_id) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.notify_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        RainNotify r9 = this.rain_notify;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.match_point_status;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.packet_icon_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.pk_id;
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
        r0.header = this.header;
        r0.notify_type = this.notify_type.intValue();
        r0.rain_notify = this.rain_notify;
        r0.match_point_status = this.match_point_status.intValue();
        r0.packet_icon_url = this.packet_icon_url;
        r0.pk_id = this.pk_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
