package ikxd.cproxy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ToastNotify extends AndroidMessage<ToastNotify, Builder> {
    public static final ProtoAdapter<ToastNotify> ADAPTER = null;
    public static final Parcelable.Creator<ToastNotify> CREATOR = null;
    public static final Boolean DEFAULT_LOGOUT = null;
    public static final String DEFAULT_MSG = "";
    public static final Boolean DEFAULT_MULTI_APP = null;
    public static final Integer DEFAULT_REASON = null;
    public static final String DEFAULT_TOAST = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean logout;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean multi_app;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String toast;

    public static final class Builder extends Message.Builder<ToastNotify, Builder> {
        public boolean logout;
        public String msg;
        public boolean multi_app;
        public int reason;
        public String toast;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ToastNotify build() {
            return new ToastNotify(this.msg, Boolean.valueOf(this.logout), Boolean.valueOf(this.multi_app), this.toast, Integer.valueOf(this.reason), super.buildUnknownFields());
        }

        public Builder logout(Boolean r1) {
            this.logout = r1.booleanValue();
            return this;
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }

        public Builder multi_app(Boolean r1) {
            this.multi_app = r1.booleanValue();
            return this;
        }

        public Builder reason(Integer r1) {
            this.reason = r1.intValue();
            return this;
        }

        public Builder toast(String r1) {
            this.toast = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ToastNotify> r0 = ProtoAdapter.newMessageAdapter(ToastNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_LOGOUT = r1;
        DEFAULT_MULTI_APP = r1;
        DEFAULT_REASON = 0;
    }

    public ToastNotify(String r8, Boolean r9, Boolean r10, String r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ToastNotify(String r2, Boolean r3, Boolean r4, String r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.msg = r2;
        this.logout = r3;
        this.multi_app = r4;
        this.toast = r5;
        this.reason = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ToastNotify) == true) goto L8;
        return false;
    L8:
        ToastNotify r6 = (ToastNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.msg, r6.msg) == false) goto L21;
        if (Internal.equals(this.logout, r6.logout) == false) goto L21;
        if (Internal.equals(this.multi_app, r6.multi_app) == false) goto L21;
        if (Internal.equals(this.toast, r6.toast) == false) goto L21;
        if (Internal.equals(this.reason, r6.reason) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.msg;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.logout;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.multi_app;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.toast;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.reason;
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
        r0.msg = this.msg;
        r0.logout = this.logout.booleanValue();
        r0.multi_app = this.multi_app.booleanValue();
        r0.toast = this.toast;
        r0.reason = this.reason.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
