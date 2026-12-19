package net.ihago.room.api.rrec;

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
public final class GetAllLabelMetasRes extends AndroidMessage<GetAllLabelMetasRes, Builder> {
    public static final ProtoAdapter<GetAllLabelMetasRes> ADAPTER = null;
    public static final Parcelable.Creator<GetAllLabelMetasRes> CREATOR = null;
    public static final Long DEFAULT_CAROUSEL_LABEL_RATIO = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long carousel_label_ratio;

    @WireField(adapter = "net.ihago.room.api.rrec.Label#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<Label> labels;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.room.api.rrec.RrecTagMeta#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<RrecTagMeta> tags;

    public static final class Builder extends Message.Builder<GetAllLabelMetasRes, Builder> {
        public long carousel_label_ratio;
        public List<Label> labels;
        public Result result;
        public List<RrecTagMeta> tags;

        public Builder() {
            this.labels = Internal.newMutableList();
            this.tags = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAllLabelMetasRes build() {
            return new GetAllLabelMetasRes(this.result, this.labels, this.tags, Long.valueOf(this.carousel_label_ratio), super.buildUnknownFields());
        }

        public Builder carousel_label_ratio(Long r3) {
            this.carousel_label_ratio = r3.longValue();
            return this;
        }

        public Builder labels(List<Label> r1) {
            Internal.checkElementsNotNull(r1);
            this.labels = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tags(List<RrecTagMeta> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetAllLabelMetasRes> r0 = ProtoAdapter.newMessageAdapter(GetAllLabelMetasRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CAROUSEL_LABEL_RATIO = 0L;
    }

    public GetAllLabelMetasRes(Result r7, List<Label> r8, List<RrecTagMeta> r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetAllLabelMetasRes(Result r2, List<Label> r3, List<RrecTagMeta> r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.labels = Internal.immutableCopyOf("labels", r3);
        this.tags = Internal.immutableCopyOf("tags", r4);
        this.carousel_label_ratio = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAllLabelMetasRes) == true) goto L8;
        return false;
    L8:
        GetAllLabelMetasRes r6 = (GetAllLabelMetasRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.labels.equals(r6.labels) == false) goto L19;
        if (this.tags.equals(r6.tags) == false) goto L19;
        if (Internal.equals(this.carousel_label_ratio, r6.carousel_label_ratio) == false) goto L19;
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
        int r5 = (((((r1 + r4) * 37) + this.labels.hashCode()) * 37) + this.tags.hashCode()) * 37;
        Long r6 = this.carousel_label_ratio;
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
        r0.labels = Internal.copyOf(this.labels);
        r0.tags = Internal.copyOf(this.tags);
        r0.carousel_label_ratio = this.carousel_label_ratio.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
