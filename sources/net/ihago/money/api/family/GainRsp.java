package net.ihago.money.api.family;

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
public final class GainRsp extends AndroidMessage<GainRsp, Builder> {
    public static final ProtoAdapter<GainRsp> ADAPTER = null;
    public static final Parcelable.Creator<GainRsp> CREATOR = null;
    public static final String DEFAULT_CONDITIONS = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String conditions;

    @WireField(adapter = "net.ihago.money.api.family.Prize#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<Prize> prizes;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GainRsp, Builder> {
        public String conditions;
        public List<Prize> prizes;
        public Result result;

        public Builder() {
            this.prizes = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GainRsp build() {
            return new GainRsp(this.result, this.prizes, this.conditions, super.buildUnknownFields());
        }

        public Builder conditions(String r1) {
            this.conditions = r1;
            return this;
        }

        public Builder prizes(List<Prize> r1) {
            Internal.checkElementsNotNull(r1);
            this.prizes = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GainRsp> r0 = ProtoAdapter.newMessageAdapter(GainRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GainRsp(Result r2, List<Prize> r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GainRsp(Result r2, List<Prize> r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.prizes = Internal.immutableCopyOf("prizes", r3);
        this.conditions = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GainRsp) == true) goto L8;
        return false;
    L8:
        GainRsp r6 = (GainRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.prizes.equals(r6.prizes) == false) goto L17;
        if (Internal.equals(this.conditions, r6.conditions) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.prizes.hashCode()) * 37;
        String r6 = this.conditions;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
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
        r0.prizes = Internal.copyOf(this.prizes);
        r0.conditions = this.conditions;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
