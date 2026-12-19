package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ZhenYiYueReq extends AndroidMessage<ZhenYiYueReq, Builder> {
    public static final ProtoAdapter<ZhenYiYueReq> ADAPTER = null;
    public static final Parcelable.Creator<ZhenYiYueReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> click_post_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> post_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> uninteresting_post_ids;

    public static final class Builder extends Message.Builder<ZhenYiYueReq, Builder> {
        public List<String> click_post_ids;
        public List<String> post_ids;
        public List<String> uninteresting_post_ids;

        public Builder() {
            this.post_ids = Internal.newMutableList();
            this.click_post_ids = Internal.newMutableList();
            this.uninteresting_post_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ZhenYiYueReq build() {
            return new ZhenYiYueReq(this.post_ids, this.click_post_ids, this.uninteresting_post_ids, super.buildUnknownFields());
        }

        public Builder click_post_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.click_post_ids = r1;
            return this;
        }

        public Builder post_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.post_ids = r1;
            return this;
        }

        public Builder uninteresting_post_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.uninteresting_post_ids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ZhenYiYueReq> r0 = ProtoAdapter.newMessageAdapter(ZhenYiYueReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ZhenYiYueReq(List<String> r2, List<String> r3, List<String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ZhenYiYueReq(List<String> r2, List<String> r3, List<String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.post_ids = Internal.immutableCopyOf("post_ids", r2);
        this.click_post_ids = Internal.immutableCopyOf("click_post_ids", r3);
        this.uninteresting_post_ids = Internal.immutableCopyOf("uninteresting_post_ids", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ZhenYiYueReq) == true) goto L8;
        return false;
    L8:
        ZhenYiYueReq r6 = (ZhenYiYueReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.post_ids.equals(r6.post_ids) == false) goto L17;
        if (this.click_post_ids.equals(r6.click_post_ids) == false) goto L17;
        if (this.uninteresting_post_ids.equals(r6.uninteresting_post_ids) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (((((unknownFields().hashCode() * 37) + this.post_ids.hashCode()) * 37) + this.click_post_ids.hashCode()) * 37) + this.uninteresting_post_ids.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.post_ids = Internal.copyOf(this.post_ids);
        r0.click_post_ids = Internal.copyOf(this.click_post_ids);
        r0.uninteresting_post_ids = Internal.copyOf(this.uninteresting_post_ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
