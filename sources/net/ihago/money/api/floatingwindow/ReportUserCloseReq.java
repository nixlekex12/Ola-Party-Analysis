package net.ihago.money.api.floatingwindow;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes11.dex */
public final class ReportUserCloseReq extends AndroidMessage<ReportUserCloseReq, Builder> {
    public static final ProtoAdapter<ReportUserCloseReq> ADAPTER = null;
    public static final Parcelable.Creator<ReportUserCloseReq> CREATOR = null;
    public static final Integer DEFAULT_ACT_TYPE = null;
    public static final String DEFAULT_FROM_SNAME = "";
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_MSG_ID = "";
    public static final EOriginType DEFAULT_ORIGIN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _origin_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = TJ.FLAG_FORCESSE2)
    public final Integer act_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 30)
    public final String from_sname;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 33)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final String msg_id;

    @WireField(adapter = "net.ihago.money.api.floatingwindow.EOriginType#ADAPTER", tag = 1)
    public final EOriginType origin;

    public static final class Builder extends Message.Builder<ReportUserCloseReq, Builder> {
        private int _origin_value;
        public int act_type;
        public String from_sname;
        public String game_id;
        public String msg_id;
        public EOriginType origin;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._origin_value = r1;
            return r1;
        }

        public Builder act_type(Integer r1) {
            this.act_type = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportUserCloseReq build() {
            return new ReportUserCloseReq(this.origin, this._origin_value, this.from_sname, this.msg_id, Integer.valueOf(this.act_type), this.game_id, super.buildUnknownFields());
        }

        public Builder from_sname(String r1) {
            this.from_sname = r1;
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder msg_id(String r1) {
            this.msg_id = r1;
            return this;
        }

        public Builder origin(EOriginType r2) {
            this.origin = r2;
            if (r2 == EOriginType.UNRECOGNIZED) goto L5;
            this._origin_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<ReportUserCloseReq> r0 = ProtoAdapter.newMessageAdapter(ReportUserCloseReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ORIGIN = EOriginType.EOriginTypeAct;
        DEFAULT_ACT_TYPE = 0;
    }

    public ReportUserCloseReq(EOriginType r9, int r10, String r11, String r12, Integer r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ReportUserCloseReq(EOriginType r2, int r3, String r4, String r5, Integer r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_ORIGIN.getValue();
        this.origin = r2;
        this._origin_value = r3;
        this.from_sname = r4;
        this.msg_id = r5;
        this.act_type = r6;
        this.game_id = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportUserCloseReq) == true) goto L8;
        return false;
    L8:
        ReportUserCloseReq r6 = (ReportUserCloseReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.origin, r6.origin) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._origin_value), Integer.valueOf(r6._origin_value)) == false) goto L23;
        if (Internal.equals(this.from_sname, r6.from_sname) == false) goto L23;
        if (Internal.equals(this.msg_id, r6.msg_id) == false) goto L23;
        if (Internal.equals(this.act_type, r6.act_type) == false) goto L23;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L23;
        return true;
    }

    public final int getOriginValue() {
        return this._origin_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        EOriginType r2 = this.origin;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._origin_value) * 37;
        String r6 = this.from_sname;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.msg_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.act_type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.game_id;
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
        r0.origin = this.origin;
        Builder.access$002(r0, this._origin_value);
        r0.from_sname = this.from_sname;
        r0.msg_id = this.msg_id;
        r0.act_type = this.act_type.intValue();
        r0.game_id = this.game_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
