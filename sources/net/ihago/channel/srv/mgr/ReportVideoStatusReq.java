package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.channel.srv.paidshow.ConfigInfo;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ReportVideoStatusReq extends AndroidMessage<ReportVideoStatusReq, Builder> {
    public static final ProtoAdapter<ReportVideoStatusReq> ADAPTER = null;
    public static final Parcelable.Creator<ReportVideoStatusReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_IS_OPEN = null;
    public static final Boolean DEFAULT_IS_PAID_SHOW = null;
    public static final Reason DEFAULT_REASON = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _reason_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_open;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean is_paid_show;

    @WireField(adapter = "net.ihago.channel.srv.paidshow.ConfigInfo#ADAPTER", tag = 7)
    public final ConfigInfo paid_show_conf;

    @WireField(adapter = "net.ihago.channel.srv.mgr.ReportVideoStatusReq$Reason#ADAPTER", tag = 4)
    public final Reason reason;

    @WireField(adapter = "net.ihago.channel.srv.mgr.TranscodeList#ADAPTER", tag = 5)
    public final TranscodeList transcode_list;

    public static final class Builder extends Message.Builder<ReportVideoStatusReq, Builder> {
        private int _reason_value;
        public String cid;
        public boolean is_open;
        public boolean is_paid_show;
        public ConfigInfo paid_show_conf;
        public Reason reason;
        public TranscodeList transcode_list;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._reason_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportVideoStatusReq build() {
            return new ReportVideoStatusReq(this.cid, Boolean.valueOf(this.is_open), this.reason, this._reason_value, this.transcode_list, Boolean.valueOf(this.is_paid_show), this.paid_show_conf, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder is_open(Boolean r1) {
            this.is_open = r1.booleanValue();
            return this;
        }

        public Builder is_paid_show(Boolean r1) {
            this.is_paid_show = r1.booleanValue();
            return this;
        }

        public Builder paid_show_conf(ConfigInfo r1) {
            this.paid_show_conf = r1;
            return this;
        }

        public Builder reason(Reason r2) {
            this.reason = r2;
            if (r2 == Reason.UNRECOGNIZED) goto L5;
            this._reason_value = r2.getValue();
        L5:
            return this;
        }

        public Builder transcode_list(TranscodeList r1) {
            this.transcode_list = r1;
            return this;
        }
    }

    public static final enum Reason extends Enum<Reason> implements WireEnum {
        private static final /* synthetic */ Reason[] $VALUES = null;
        public static final ProtoAdapter<Reason> ADAPTER = null;
        public static final Reason TRANSCODE_MODE_CHANGE = null;
        public static final Reason UNRECOGNIZED = null;
        public static final Reason VIDEO_START = null;
        public static final Reason VIDEO_STOP = null;
        private final int value;

        static {
            Reason r0 = new Reason("VIDEO_STOP", 0, 0);
            VIDEO_STOP = r0;
            Reason r1 = new Reason("VIDEO_START", 1, 1);
            VIDEO_START = r1;
            Reason r3 = new Reason("TRANSCODE_MODE_CHANGE", 2, 2);
            TRANSCODE_MODE_CHANGE = r3;
            Reason r5 = new Reason("UNRECOGNIZED", 3, -1);
            UNRECOGNIZED = r5;
            $VALUES = new Reason[]{r0, r1, r3, r5};
            ADAPTER = ProtoAdapter.newEnumAdapter(Reason.class);
        }

        private Reason(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static Reason fromValue(int r1) {
            if (r1 == 0) goto L14;
            if (r1 == 1) goto L12;
            if (r1 == 2) goto L10;
            return UNRECOGNIZED;
        L10:
            return TRANSCODE_MODE_CHANGE;
        L12:
            return VIDEO_START;
        L14:
            return VIDEO_STOP;
        }

        public static Reason valueOf(String r1) {
            return (Reason) Enum.valueOf(Reason.class, r1);
        }

        public static Reason[] values() {
            return (Reason[]) $VALUES.clone();
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }
    }

    static {
        ProtoAdapter<ReportVideoStatusReq> r0 = ProtoAdapter.newMessageAdapter(ReportVideoStatusReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_OPEN = r1;
        DEFAULT_REASON = Reason.VIDEO_STOP;
        DEFAULT_IS_PAID_SHOW = r1;
    }

    public ReportVideoStatusReq(String r10, Boolean r11, Reason r12, int r13, TranscodeList r14, Boolean r15, ConfigInfo r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public ReportVideoStatusReq(String r2, Boolean r3, Reason r4, int r5, TranscodeList r6, Boolean r7, ConfigInfo r8, ByteString r9) {
        super(ADAPTER, r9);
        DEFAULT_REASON.getValue();
        this.cid = r2;
        this.is_open = r3;
        this.reason = r4;
        this._reason_value = r5;
        this.transcode_list = r6;
        this.is_paid_show = r7;
        this.paid_show_conf = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportVideoStatusReq) == true) goto L8;
        return false;
    L8:
        ReportVideoStatusReq r6 = (ReportVideoStatusReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L25;
        if (Internal.equals(this.is_open, r6.is_open) == false) goto L25;
        if (Internal.equals(this.reason, r6.reason) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._reason_value), Integer.valueOf(r6._reason_value)) == false) goto L25;
        if (Internal.equals(this.transcode_list, r6.transcode_list) == false) goto L25;
        if (Internal.equals(this.is_paid_show, r6.is_paid_show) == false) goto L25;
        if (Internal.equals(this.paid_show_conf, r6.paid_show_conf) == false) goto L25;
        return true;
    }

    public final int getReasonValue() {
        return this._reason_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_open;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Reason r9 = this.reason;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this._reason_value) * 37;
        TranscodeList r12 = this.transcode_list;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.is_paid_show;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        ConfigInfo r18 = this.paid_show_conf;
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
        r0.cid = this.cid;
        r0.is_open = this.is_open.booleanValue();
        r0.reason = this.reason;
        Builder.access$002(r0, this._reason_value);
        r0.transcode_list = this.transcode_list;
        r0.is_paid_show = this.is_paid_show.booleanValue();
        r0.paid_show_conf = this.paid_show_conf;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
