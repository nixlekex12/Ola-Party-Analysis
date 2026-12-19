package net.ihago.money.api.partylive;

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
    public static final String DEFAULT_LABEL = "";
    public static final String DEFAULT_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String name;

    @WireField(adapter = "net.ihago.money.api.partylive.SubRankLabel#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<SubRankLabel> sub_rank_labels;

    public static final class Builder extends Message.Builder<LabelConfig, Builder> {
        public String label;
        public String name;
        public List<SubRankLabel> sub_rank_labels;

        public Builder() {
            this.sub_rank_labels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LabelConfig build() {
            return new LabelConfig(this.name, this.label, this.sub_rank_labels, super.buildUnknownFields());
        }

        public Builder label(String r1) {
            this.label = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder sub_rank_labels(List<SubRankLabel> r1) {
            Internal.checkElementsNotNull(r1);
            this.sub_rank_labels = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<LabelConfig> r0 = ProtoAdapter.newMessageAdapter(LabelConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public LabelConfig(String r2, String r3, List<SubRankLabel> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public LabelConfig(String r2, String r3, List<SubRankLabel> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.name = r2;
        this.label = r3;
        this.sub_rank_labels = Internal.immutableCopyOf("sub_rank_labels", r4);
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
    L17:
        return false;
    L11:
        if (Internal.equals(this.name, r6.name) == false) goto L17;
        if (Internal.equals(this.label, r6.label) == false) goto L17;
        if (this.sub_rank_labels.equals(r6.sub_rank_labels) == false) goto L17;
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
        String r6 = this.label;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.sub_rank_labels.hashCode();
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
        r0.label = this.label;
        r0.sub_rank_labels = Internal.copyOf(this.sub_rank_labels);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
