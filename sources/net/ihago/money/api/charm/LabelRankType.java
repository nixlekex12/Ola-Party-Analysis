package net.ihago.money.api.charm;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class LabelRankType extends AndroidMessage<LabelRankType, Builder> {
    public static final ProtoAdapter<LabelRankType> ADAPTER = null;
    public static final Parcelable.Creator<LabelRankType> CREATOR = null;
    public static final Integer DEFAULT_RANK_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public final List<Integer> date_types;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer rank_type;

    public static final class Builder extends Message.Builder<LabelRankType, Builder> {
        public List<Integer> date_types;
        public int rank_type;

        public Builder() {
            this.date_types = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LabelRankType build() {
            return new LabelRankType(Integer.valueOf(this.rank_type), this.date_types, super.buildUnknownFields());
        }

        public Builder date_types(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.date_types = r1;
            return this;
        }

        public Builder rank_type(Integer r1) {
            this.rank_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<LabelRankType> r0 = ProtoAdapter.newMessageAdapter(LabelRankType.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RANK_TYPE = 0;
    }

    public LabelRankType(Integer r2, List<Integer> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public LabelRankType(Integer r2, List<Integer> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.rank_type = r2;
        this.date_types = Internal.immutableCopyOf("date_types", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LabelRankType) == true) goto L8;
        return false;
    L8:
        LabelRankType r6 = (LabelRankType) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.rank_type, r6.rank_type) == false) goto L15;
        if (this.date_types.equals(r6.date_types) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.rank_type;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.date_types.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.rank_type = this.rank_type.intValue();
        r0.date_types = Internal.copyOf(this.date_types);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
