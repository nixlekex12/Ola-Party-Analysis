package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TestAwardLottoReq extends AndroidMessage<TestAwardLottoReq, Builder> {
    public static final ProtoAdapter<TestAwardLottoReq> ADAPTER = null;
    public static final Parcelable.Creator<TestAwardLottoReq> CREATOR = null;
    public static final Integer DEFAULT_MATCH_COUNT = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer match_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<TestAwardLottoReq, Builder> {
        public BaseReq base;
        public int match_count;
        public long uid;

        public Builder() {
        }

        public Builder base(BaseReq r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TestAwardLottoReq build() {
            return new TestAwardLottoReq(this.base, Long.valueOf(this.uid), Integer.valueOf(this.match_count), super.buildUnknownFields());
        }

        public Builder match_count(Integer r1) {
            this.match_count = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TestAwardLottoReq> r0 = ProtoAdapter.newMessageAdapter(TestAwardLottoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_MATCH_COUNT = 0;
    }

    public TestAwardLottoReq(BaseReq r2, Long r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public TestAwardLottoReq(BaseReq r2, Long r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.base = r2;
        this.uid = r3;
        this.match_count = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TestAwardLottoReq) == true) goto L8;
        return false;
    L8:
        TestAwardLottoReq r6 = (TestAwardLottoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L17;
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (Internal.equals(this.match_count, r6.match_count) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        BaseReq r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.match_count;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.base = this.base;
        r0.uid = this.uid.longValue();
        r0.match_count = this.match_count.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
