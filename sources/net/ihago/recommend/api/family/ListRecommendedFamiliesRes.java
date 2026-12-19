package net.ihago.recommend.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ListRecommendedFamiliesRes extends AndroidMessage<ListRecommendedFamiliesRes, Builder> {
    public static final ProtoAdapter<ListRecommendedFamiliesRes> ADAPTER = null;
    public static final Parcelable.Creator<ListRecommendedFamiliesRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.recommend.api.family.Family#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<Family> family;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<ListRecommendedFamiliesRes, Builder> {
        public List<Family> family;
        public Page page;
        public Result result;

        public Builder() {
            this.family = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListRecommendedFamiliesRes build() {
            return new ListRecommendedFamiliesRes(this.result, this.page, this.family, super.buildUnknownFields());
        }

        public Builder family(List<Family> r1) {
            Internal.checkElementsNotNull(r1);
            this.family = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ListRecommendedFamiliesRes> r0 = ProtoAdapter.newMessageAdapter(ListRecommendedFamiliesRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ListRecommendedFamiliesRes(Result r2, Page r3, List<Family> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ListRecommendedFamiliesRes(Result r2, Page r3, List<Family> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.page = r3;
        this.family = Internal.immutableCopyOf("family", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListRecommendedFamiliesRes) == true) goto L8;
        return false;
    L8:
        ListRecommendedFamiliesRes r6 = (ListRecommendedFamiliesRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.page, r6.page) == false) goto L17;
        if (this.family.equals(r6.family) == false) goto L17;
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
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.family.hashCode();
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
        r0.page = this.page;
        r0.family = Internal.copyOf(this.family);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
