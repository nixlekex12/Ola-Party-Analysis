package net.ihago.money.api.busitask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetConfigRes extends AndroidMessage<GetConfigRes, Builder> {
    public static final ProtoAdapter<GetConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigRes> CREATOR = null;
    public static final String DEFAULT_AID = "";
    public static final Long DEFAULT_PER_CRYSTAL_SHINE = null;
    public static final Long DEFAULT_REMAIN_SECONDS = null;
    public static final Long DEFAULT_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String aid;

    @WireField(adapter = "net.ihago.money.api.busitask.TaskLvInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<TaskLvInfo> meta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long per_crystal_shine;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long remain_seconds;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long ts;

    public static final class Builder extends Message.Builder<GetConfigRes, Builder> {
        public String aid;
        public List<TaskLvInfo> meta;
        public long per_crystal_shine;
        public long remain_seconds;
        public Result result;
        public long ts;

        public Builder() {
            this.meta = Internal.newMutableList();
        }

        public Builder aid(String r1) {
            this.aid = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigRes build() {
            return new GetConfigRes(this.result, this.aid, Long.valueOf(this.ts), Long.valueOf(this.remain_seconds), this.meta, Long.valueOf(this.per_crystal_shine), super.buildUnknownFields());
        }

        public Builder meta(List<TaskLvInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.meta = r1;
            return this;
        }

        public Builder per_crystal_shine(Long r3) {
            this.per_crystal_shine = r3.longValue();
            return this;
        }

        public Builder remain_seconds(Long r3) {
            this.remain_seconds = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder ts(Long r3) {
            this.ts = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TS = 0L;
        DEFAULT_REMAIN_SECONDS = 0L;
        DEFAULT_PER_CRYSTAL_SHINE = 0L;
    }

    public GetConfigRes(Result r9, String r10, Long r11, Long r12, List<TaskLvInfo> r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetConfigRes(Result r2, String r3, Long r4, Long r5, List<TaskLvInfo> r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.aid = r3;
        this.ts = r4;
        this.remain_seconds = r5;
        this.meta = Internal.immutableCopyOf("meta", r6);
        this.per_crystal_shine = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigRes) == true) goto L8;
        return false;
    L8:
        GetConfigRes r6 = (GetConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.aid, r6.aid) == false) goto L23;
        if (Internal.equals(this.ts, r6.ts) == false) goto L23;
        if (Internal.equals(this.remain_seconds, r6.remain_seconds) == false) goto L23;
        if (this.meta.equals(r6.meta) == false) goto L23;
        if (Internal.equals(this.per_crystal_shine, r6.per_crystal_shine) == false) goto L23;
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
        String r6 = this.aid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.ts;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.remain_seconds;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.meta.hashCode()) * 37;
        Long r15 = this.per_crystal_shine;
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
        r0.aid = this.aid;
        r0.ts = this.ts.longValue();
        r0.remain_seconds = this.remain_seconds.longValue();
        r0.meta = Internal.copyOf(this.meta);
        r0.per_crystal_shine = this.per_crystal_shine.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
