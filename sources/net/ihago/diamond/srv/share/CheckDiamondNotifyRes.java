package net.ihago.diamond.srv.share;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CheckDiamondNotifyRes extends AndroidMessage<CheckDiamondNotifyRes, Builder> {
    public static final ProtoAdapter<CheckDiamondNotifyRes> ADAPTER = null;
    public static final Parcelable.Creator<CheckDiamondNotifyRes> CREATOR = null;
    public static final Boolean DEFAULT_GRAY = null;
    public static final Long DEFAULT_INCRDIAMONDS = null;
    public static final Boolean DEFAULT_NEEDNOTIFY = null;
    public static final Integer DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean gray;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long incrDiamonds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean needNotify;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer version;

    public static final class Builder extends Message.Builder<CheckDiamondNotifyRes, Builder> {
        public boolean gray;
        public long incrDiamonds;
        public boolean needNotify;
        public Result result;
        public int version;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CheckDiamondNotifyRes build() {
            return new CheckDiamondNotifyRes(this.result, Boolean.valueOf(this.gray), Boolean.valueOf(this.needNotify), Long.valueOf(this.incrDiamonds), Integer.valueOf(this.version), super.buildUnknownFields());
        }

        public Builder gray(Boolean r1) {
            this.gray = r1.booleanValue();
            return this;
        }

        public Builder incrDiamonds(Long r3) {
            this.incrDiamonds = r3.longValue();
            return this;
        }

        public Builder needNotify(Boolean r1) {
            this.needNotify = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder version(Integer r1) {
            this.version = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CheckDiamondNotifyRes> r0 = ProtoAdapter.newMessageAdapter(CheckDiamondNotifyRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_GRAY = r1;
        DEFAULT_NEEDNOTIFY = r1;
        DEFAULT_INCRDIAMONDS = 0L;
        DEFAULT_VERSION = 0;
    }

    public CheckDiamondNotifyRes(Result r8, Boolean r9, Boolean r10, Long r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public CheckDiamondNotifyRes(Result r2, Boolean r3, Boolean r4, Long r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.gray = r3;
        this.needNotify = r4;
        this.incrDiamonds = r5;
        this.version = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CheckDiamondNotifyRes) == true) goto L8;
        return false;
    L8:
        CheckDiamondNotifyRes r6 = (CheckDiamondNotifyRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.gray, r6.gray) == false) goto L21;
        if (Internal.equals(this.needNotify, r6.needNotify) == false) goto L21;
        if (Internal.equals(this.incrDiamonds, r6.incrDiamonds) == false) goto L21;
        if (Internal.equals(this.version, r6.version) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.gray;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.needNotify;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.incrDiamonds;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.version;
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
        r0.result = this.result;
        r0.gray = this.gray.booleanValue();
        r0.needNotify = this.needNotify.booleanValue();
        r0.incrDiamonds = this.incrDiamonds.longValue();
        r0.version = this.version.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
