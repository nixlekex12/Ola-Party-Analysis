package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserBeansInfoRes extends AndroidMessage<GetUserBeansInfoRes, Builder> {
    public static final ProtoAdapter<GetUserBeansInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserBeansInfoRes> CREATOR = null;
    public static final Long DEFAULT_AVAILABLE_BEANS = null;
    public static final Long DEFAULT_AVAILABLE_SUPER_BEAN = null;
    public static final Long DEFAULT_HISTORY_BEANS = null;
    public static final Long DEFAULT_HISTORY_SUPER_BEAN = null;
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long available_beans;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long available_super_bean;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long history_beans;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long history_super_bean;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sequence;

    public static final class Builder extends Message.Builder<GetUserBeansInfoRes, Builder> {
        public long available_beans;
        public long available_super_bean;
        public long history_beans;
        public long history_super_bean;
        public Result result;
        public long sequence;

        public Builder() {
        }

        public Builder available_beans(Long r3) {
            this.available_beans = r3.longValue();
            return this;
        }

        public Builder available_super_bean(Long r3) {
            this.available_super_bean = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserBeansInfoRes build() {
            return new GetUserBeansInfoRes(this.result, Long.valueOf(this.sequence), Long.valueOf(this.history_beans), Long.valueOf(this.available_beans), Long.valueOf(this.history_super_bean), Long.valueOf(this.available_super_bean), super.buildUnknownFields());
        }

        public Builder history_beans(Long r3) {
            this.history_beans = r3.longValue();
            return this;
        }

        public Builder history_super_bean(Long r3) {
            this.history_super_bean = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserBeansInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetUserBeansInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_HISTORY_BEANS = 0L;
        DEFAULT_AVAILABLE_BEANS = 0L;
        DEFAULT_HISTORY_SUPER_BEAN = 0L;
        DEFAULT_AVAILABLE_SUPER_BEAN = 0L;
    }

    public GetUserBeansInfoRes(Result r9, Long r10, Long r11, Long r12, Long r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetUserBeansInfoRes(Result r2, Long r3, Long r4, Long r5, Long r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.sequence = r3;
        this.history_beans = r4;
        this.available_beans = r5;
        this.history_super_bean = r6;
        this.available_super_bean = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserBeansInfoRes) == true) goto L8;
        return false;
    L8:
        GetUserBeansInfoRes r6 = (GetUserBeansInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L23;
        if (Internal.equals(this.history_beans, r6.history_beans) == false) goto L23;
        if (Internal.equals(this.available_beans, r6.available_beans) == false) goto L23;
        if (Internal.equals(this.history_super_bean, r6.history_super_bean) == false) goto L23;
        if (Internal.equals(this.available_super_bean, r6.available_super_bean) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.sequence;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.history_beans;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.available_beans;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.history_super_bean;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.available_super_bean;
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
        r0.result = this.result;
        r0.sequence = this.sequence.longValue();
        r0.history_beans = this.history_beans.longValue();
        r0.available_beans = this.available_beans.longValue();
        r0.history_super_bean = this.history_super_bean.longValue();
        r0.available_super_bean = this.available_super_bean.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
