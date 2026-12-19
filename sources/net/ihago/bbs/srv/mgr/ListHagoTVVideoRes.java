package net.ihago.bbs.srv.mgr;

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

/* JADX INFO: loaded from: classes10.dex */
public final class ListHagoTVVideoRes extends AndroidMessage<ListHagoTVVideoRes, Builder> {
    public static final ProtoAdapter<ListHagoTVVideoRes> ADAPTER = null;
    public static final Parcelable.Creator<ListHagoTVVideoRes> CREATOR = null;
    public static final String DEFAULT_NEXT_TAG = "";
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String next_tag;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<PostInfo> posts;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String token;

    public static final class Builder extends Message.Builder<ListHagoTVVideoRes, Builder> {
        public String next_tag;
        public Page page;
        public List<PostInfo> posts;
        public Result result;
        public String token;

        public Builder() {
            this.posts = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListHagoTVVideoRes build() {
            return new ListHagoTVVideoRes(this.result, this.page, this.next_tag, this.posts, this.token, super.buildUnknownFields());
        }

        public Builder next_tag(String r1) {
            this.next_tag = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder posts(List<PostInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.posts = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ListHagoTVVideoRes> r0 = ProtoAdapter.newMessageAdapter(ListHagoTVVideoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ListHagoTVVideoRes(Result r8, Page r9, String r10, List<PostInfo> r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ListHagoTVVideoRes(Result r2, Page r3, String r4, List<PostInfo> r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.page = r3;
        this.next_tag = r4;
        this.posts = Internal.immutableCopyOf("posts", r5);
        this.token = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListHagoTVVideoRes) == true) goto L8;
        return false;
    L8:
        ListHagoTVVideoRes r6 = (ListHagoTVVideoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        if (Internal.equals(this.next_tag, r6.next_tag) == false) goto L21;
        if (this.posts.equals(r6.posts) == false) goto L21;
        if (Internal.equals(this.token, r6.token) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.next_tag;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.posts.hashCode()) * 37;
        String r12 = this.token;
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
        r0.result = this.result;
        r0.page = this.page;
        r0.next_tag = this.next_tag;
        r0.posts = Internal.copyOf(this.posts);
        r0.token = this.token;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
