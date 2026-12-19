package net.ihago.money.api.comnotify;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ComNotifyMsg extends AndroidMessage<ComNotifyMsg, Builder> {
    public static final ProtoAdapter<ComNotifyMsg> ADAPTER = null;
    public static final Parcelable.Creator<ComNotifyMsg> CREATOR = null;
    public static final NotifyUri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.comnotify.OutSideMsg#ADAPTER", tag = 11)
    public final OutSideMsg out_side;

    @WireField(adapter = "net.ihago.money.api.comnotify.PopNotifyMsg#ADAPTER", tag = 10)
    public final PopNotifyMsg pop_notify;

    @WireField(adapter = "net.ihago.money.api.comnotify.ToastMsg#ADAPTER", tag = 12)
    public final ToastMsg toast;

    @WireField(adapter = "net.ihago.money.api.comnotify.NotifyUri#ADAPTER", tag = 2)
    public final NotifyUri uri;

    public static final class Builder extends Message.Builder<ComNotifyMsg, Builder> {
        private int _uri_value;
        public Header header;
        public OutSideMsg out_side;
        public PopNotifyMsg pop_notify;
        public ToastMsg toast;
        public NotifyUri uri;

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
        public ComNotifyMsg build() {
            return new ComNotifyMsg(this.header, this.uri, this._uri_value, this.pop_notify, this.out_side, this.toast, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder out_side(OutSideMsg r1) {
            this.out_side = r1;
            return this;
        }

        public Builder pop_notify(PopNotifyMsg r1) {
            this.pop_notify = r1;
            return this;
        }

        public Builder toast(ToastMsg r1) {
            this.toast = r1;
            return this;
        }

        public Builder uri(NotifyUri r2) {
            this.uri = r2;
            if (r2 == NotifyUri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<ComNotifyMsg> r0 = ProtoAdapter.newMessageAdapter(ComNotifyMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = NotifyUri.kUriNone;
    }

    public ComNotifyMsg(Header r9, NotifyUri r10, int r11, PopNotifyMsg r12, OutSideMsg r13, ToastMsg r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ComNotifyMsg(Header r2, NotifyUri r3, int r4, PopNotifyMsg r5, OutSideMsg r6, ToastMsg r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.pop_notify = r5;
        this.out_side = r6;
        this.toast = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ComNotifyMsg) == true) goto L8;
        return false;
    L8:
        ComNotifyMsg r6 = (ComNotifyMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L23;
        if (Internal.equals(this.uri, r6.uri) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L23;
        if (Internal.equals(this.pop_notify, r6.pop_notify) == false) goto L23;
        if (Internal.equals(this.out_side, r6.out_side) == false) goto L23;
        if (Internal.equals(this.toast, r6.toast) == false) goto L23;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        NotifyUri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        PopNotifyMsg r9 = this.pop_notify;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        OutSideMsg r12 = this.out_side;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        ToastMsg r15 = this.toast;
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
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.pop_notify = this.pop_notify;
        r0.out_side = this.out_side;
        r0.toast = this.toast;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
