package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CalculatorNotify extends AndroidMessage<CalculatorNotify, Builder> {
    public static final ProtoAdapter<CalculatorNotify> ADAPTER = null;
    public static final Parcelable.Creator<CalculatorNotify> CREATOR = null;
    public static final CalculatorBcUri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.room.api.calculator.CharmValueRaiseNotify#ADAPTER", tag = 14)
    public final CharmValueRaiseNotify charm_raise;

    @WireField(adapter = "net.ihago.room.api.calculator.CloseCalculatorNotify#ADAPTER", tag = 11)
    public final CloseCalculatorNotify close;

    @WireField(adapter = "net.ihago.room.api.calculator.ForceCloseCalculatorNotify#ADAPTER", tag = 12)
    public final ForceCloseCalculatorNotify force_close;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.room.api.calculator.OpenCalculatorNotify#ADAPTER", tag = 10)
    public final OpenCalculatorNotify open;

    @WireField(adapter = "net.ihago.room.api.calculator.ResetCalculatorNotify#ADAPTER", tag = 13)
    public final ResetCalculatorNotify reset;

    @WireField(adapter = "net.ihago.room.api.calculator.CalculatorBcUri#ADAPTER", tag = 2)
    public final CalculatorBcUri uri;

    public static final class Builder extends Message.Builder<CalculatorNotify, Builder> {
        private int _uri_value;
        public CharmValueRaiseNotify charm_raise;
        public CloseCalculatorNotify close;
        public ForceCloseCalculatorNotify force_close;
        public Header header;
        public OpenCalculatorNotify open;
        public ResetCalculatorNotify reset;
        public CalculatorBcUri uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CalculatorNotify build() {
            return new CalculatorNotify(this.header, this.uri, this._uri_value, this.open, this.close, this.force_close, this.reset, this.charm_raise, super.buildUnknownFields());
        }

        public Builder charm_raise(CharmValueRaiseNotify r1) {
            this.charm_raise = r1;
            return this;
        }

        public Builder close(CloseCalculatorNotify r1) {
            this.close = r1;
            return this;
        }

        public Builder force_close(ForceCloseCalculatorNotify r1) {
            this.force_close = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder open(OpenCalculatorNotify r1) {
            this.open = r1;
            return this;
        }

        public Builder reset(ResetCalculatorNotify r1) {
            this.reset = r1;
            return this;
        }

        public Builder uri(CalculatorBcUri r2) {
            this.uri = r2;
            if (r2 == CalculatorBcUri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<CalculatorNotify> r0 = ProtoAdapter.newMessageAdapter(CalculatorNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = CalculatorBcUri.UriNone;
    }

    public CalculatorNotify(Header r11, CalculatorBcUri r12, int r13, OpenCalculatorNotify r14, CloseCalculatorNotify r15, ForceCloseCalculatorNotify r16, ResetCalculatorNotify r17, CharmValueRaiseNotify r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public CalculatorNotify(Header r2, CalculatorBcUri r3, int r4, OpenCalculatorNotify r5, CloseCalculatorNotify r6, ForceCloseCalculatorNotify r7, ResetCalculatorNotify r8, CharmValueRaiseNotify r9, ByteString r10) {
        super(ADAPTER, r10);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.open = r5;
        this.close = r6;
        this.force_close = r7;
        this.reset = r8;
        this.charm_raise = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CalculatorNotify) == true) goto L8;
        return false;
    L8:
        CalculatorNotify r6 = (CalculatorNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L27;
        if (Internal.equals(this.uri, r6.uri) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L27;
        if (Internal.equals(this.open, r6.open) == false) goto L27;
        if (Internal.equals(this.close, r6.close) == false) goto L27;
        if (Internal.equals(this.force_close, r6.force_close) == false) goto L27;
        if (Internal.equals(this.reset, r6.reset) == false) goto L27;
        if (Internal.equals(this.charm_raise, r6.charm_raise) == false) goto L27;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        CalculatorBcUri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        OpenCalculatorNotify r9 = this.open;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        CloseCalculatorNotify r12 = this.close;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        ForceCloseCalculatorNotify r15 = this.force_close;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        ResetCalculatorNotify r18 = this.reset;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        CharmValueRaiseNotify r21 = this.charm_raise;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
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
        r0.open = this.open;
        r0.close = this.close;
        r0.force_close = this.force_close;
        r0.reset = this.reset;
        r0.charm_raise = this.charm_raise;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
