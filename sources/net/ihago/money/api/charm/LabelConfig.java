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
public final class LabelConfig extends AndroidMessage<LabelConfig, Builder> {
    public static final ProtoAdapter<LabelConfig> ADAPTER = null;
    public static final Parcelable.Creator<LabelConfig> CREATOR = null;
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_RANK_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public final List<Integer> date_types;

    @WireField(adapter = "net.ihago.money.api.charm.LabelRankType#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<LabelRankType> label_rank_types;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String rank_url;

    public static final class Builder extends Message.Builder<LabelConfig, Builder> {
        public List<Integer> date_types;
        public List<LabelRankType> label_rank_types;
        public String name;
        public String rank_url;

        public Builder() {
            this.date_types = Internal.newMutableList();
            this.label_rank_types = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LabelConfig build() {
            return new LabelConfig(this.name, this.rank_url, this.date_types, this.label_rank_types, super.buildUnknownFields());
        }

        public Builder date_types(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.date_types = r1;
            return this;
        }

        public Builder label_rank_types(List<LabelRankType> r1) {
            Internal.checkElementsNotNull(r1);
            this.label_rank_types = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder rank_url(String r1) {
            this.rank_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<LabelConfig> r0 = ProtoAdapter.newMessageAdapter(LabelConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public LabelConfig(String r7, String r8, List<Integer> r9, List<LabelRankType> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public LabelConfig(String r2, String r3, List<Integer> r4, List<LabelRankType> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.name = r2;
        this.rank_url = r3;
        this.date_types = Internal.immutableCopyOf("date_types", r4);
        this.label_rank_types = Internal.immutableCopyOf("label_rank_types", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LabelConfig) == true) goto L8;
        return false;
    L8:
        LabelConfig r6 = (LabelConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.name, r6.name) == false) goto L19;
        if (Internal.equals(this.rank_url, r6.rank_url) == false) goto L19;
        if (this.date_types.equals(r6.date_types) == false) goto L19;
        if (this.label_rank_types.equals(r6.label_rank_types) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.rank_url;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((r5 + r3) * 37) + this.date_types.hashCode()) * 37) + this.label_rank_types.hashCode();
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
        r0.name = this.name;
        r0.rank_url = this.rank_url;
        r0.date_types = Internal.copyOf(this.date_types);
        r0.label_rank_types = Internal.copyOf(this.label_rank_types);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
