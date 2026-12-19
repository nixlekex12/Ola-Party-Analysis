package net.ihago.money.api.spinach;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SpinachNotify extends AndroidMessage<SpinachNotify, Builder> {
    public static final ProtoAdapter<SpinachNotify> ADAPTER = null;
    public static final Parcelable.Creator<SpinachNotify> CREATOR = null;
    public static final Long DEFAULT_TIME = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.money.api.spinach.AutoStartInfo#ADAPTER", tag = 16)
    public final AutoStartInfo auto_start_info;

    @WireField(adapter = "net.ihago.money.api.spinach.CancelInfo#ADAPTER", tag = 14)
    public final CancelInfo cancel_info;

    @WireField(adapter = "net.ihago.money.api.spinach.CloseInfo#ADAPTER", tag = 12)
    public final CloseInfo close_info;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.spinach.JoinInfo#ADAPTER", tag = 13)
    public final JoinInfo join_info;

    @WireField(adapter = "net.ihago.money.api.spinach.NotPaidInfo#ADAPTER", tag = 17)
    public final NotPaidInfo not_paid_info;

    @WireField(adapter = "net.ihago.money.api.spinach.OpenInfo#ADAPTER", tag = 11)
    public final OpenInfo open_info;

    @WireField(adapter = "net.ihago.money.api.spinach.ResultInfo#ADAPTER", tag = 15)
    public final ResultInfo result_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long time;

    @WireField(adapter = "net.ihago.money.api.spinach.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    public static final class Builder extends Message.Builder<SpinachNotify, Builder> {
        private int _uri_value;
        public AutoStartInfo auto_start_info;
        public CancelInfo cancel_info;
        public CloseInfo close_info;
        public Header header;
        public JoinInfo join_info;
        public NotPaidInfo not_paid_info;
        public OpenInfo open_info;
        public ResultInfo result_info;
        public long time;
        public Uri uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        public Builder auto_start_info(AutoStartInfo r1) {
            this.auto_start_info = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SpinachNotify build() {
            return new SpinachNotify(this.header, this.uri, this._uri_value, Long.valueOf(this.time), this.open_info, this.close_info, this.join_info, this.cancel_info, this.result_info, this.auto_start_info, this.not_paid_info, super.buildUnknownFields());
        }

        public Builder cancel_info(CancelInfo r1) {
            this.cancel_info = r1;
            return this;
        }

        public Builder close_info(CloseInfo r1) {
            this.close_info = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder join_info(JoinInfo r1) {
            this.join_info = r1;
            return this;
        }

        public Builder not_paid_info(NotPaidInfo r1) {
            this.not_paid_info = r1;
            return this;
        }

        public Builder open_info(OpenInfo r1) {
            this.open_info = r1;
            return this;
        }

        public Builder result_info(ResultInfo r1) {
            this.result_info = r1;
            return this;
        }

        public Builder time(Long r3) {
            this.time = r3.longValue();
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<SpinachNotify> r0 = ProtoAdapter.newMessageAdapter(SpinachNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.UriNone;
        DEFAULT_TIME = 0L;
    }

    public SpinachNotify(Header r14, Uri r15, int r16, Long r17, OpenInfo r18, CloseInfo r19, JoinInfo r20, CancelInfo r21, ResultInfo r22, AutoStartInfo r23, NotPaidInfo r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public SpinachNotify(Header r2, Uri r3, int r4, Long r5, OpenInfo r6, CloseInfo r7, JoinInfo r8, CancelInfo r9, ResultInfo r10, AutoStartInfo r11, NotPaidInfo r12, ByteString r13) {
        super(ADAPTER, r13);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.time = r5;
        this.open_info = r6;
        this.close_info = r7;
        this.join_info = r8;
        this.cancel_info = r9;
        this.result_info = r10;
        this.auto_start_info = r11;
        this.not_paid_info = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SpinachNotify) == true) goto L8;
        return false;
    L8:
        SpinachNotify r6 = (SpinachNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L33;
        if (Internal.equals(this.uri, r6.uri) == false) goto L33;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L33;
        if (Internal.equals(this.time, r6.time) == false) goto L33;
        if (Internal.equals(this.open_info, r6.open_info) == false) goto L33;
        if (Internal.equals(this.close_info, r6.close_info) == false) goto L33;
        if (Internal.equals(this.join_info, r6.join_info) == false) goto L33;
        if (Internal.equals(this.cancel_info, r6.cancel_info) == false) goto L33;
        if (Internal.equals(this.result_info, r6.result_info) == false) goto L33;
        if (Internal.equals(this.auto_start_info, r6.auto_start_info) == false) goto L33;
        if (Internal.equals(this.not_paid_info, r6.not_paid_info) == false) goto L33;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Uri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        Long r9 = this.time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        OpenInfo r12 = this.open_info;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        CloseInfo r15 = this.close_info;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        JoinInfo r18 = this.join_info;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        CancelInfo r21 = this.cancel_info;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        ResultInfo r24 = this.result_info;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        AutoStartInfo r27 = this.auto_start_info;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        NotPaidInfo r30 = this.not_paid_info;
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
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.time = this.time.longValue();
        r0.open_info = this.open_info;
        r0.close_info = this.close_info;
        r0.join_info = this.join_info;
        r0.cancel_info = this.cancel_info;
        r0.result_info = this.result_info;
        r0.auto_start_info = this.auto_start_info;
        r0.not_paid_info = this.not_paid_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
