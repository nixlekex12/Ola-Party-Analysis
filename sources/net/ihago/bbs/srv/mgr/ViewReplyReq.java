package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ViewReplyReq extends AndroidMessage<ViewReplyReq, Builder> {
    public static final ProtoAdapter<ViewReplyReq> ADAPTER = null;
    public static final Parcelable.Creator<ViewReplyReq> CREATOR = null;
    public static final String DEFAULT_POST_ID = "";
    public static final Integer DEFAULT_POST_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Page#ADAPTER", tag = 10)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String post_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer post_type;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostInfo#ADAPTER", tag = 20)
    public final PostInfo selector;

    public static final class Builder extends Message.Builder<ViewReplyReq, Builder> {
        public Page page;
        public String post_id;
        public int post_type;
        public PostInfo selector;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ViewReplyReq build() {
            return new ViewReplyReq(this.post_id, Integer.valueOf(this.post_type), this.page, this.selector, super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder post_id(String r1) {
            this.post_id = r1;
            return this;
        }

        public Builder post_type(Integer r1) {
            this.post_type = r1.intValue();
            return this;
        }

        public Builder selector(PostInfo r1) {
            this.selector = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ViewReplyReq> r0 = ProtoAdapter.newMessageAdapter(ViewReplyReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_POST_TYPE = 0;
    }

    public ViewReplyReq(String r7, Integer r8, Page r9, PostInfo r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ViewReplyReq(String r2, Integer r3, Page r4, PostInfo r5, ByteString r6) {
        super(ADAPTER, r6);
        this.post_id = r2;
        this.post_type = r3;
        this.page = r4;
        this.selector = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ViewReplyReq) == true) goto L8;
        return false;
    L8:
        ViewReplyReq r6 = (ViewReplyReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.post_id, r6.post_id) == false) goto L19;
        if (Internal.equals(this.post_type, r6.post_type) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (Internal.equals(this.selector, r6.selector) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.post_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.post_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Page r9 = this.page;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        PostInfo r12 = this.selector;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.post_id = this.post_id;
        r0.post_type = this.post_type.intValue();
        r0.page = this.page;
        r0.selector = this.selector;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
