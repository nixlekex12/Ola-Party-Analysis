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
public final class GetTabPageRes extends AndroidMessage<GetTabPageRes, Builder> {
    public static final ProtoAdapter<GetTabPageRes> ADAPTER = null;
    public static final Parcelable.Creator<GetTabPageRes> CREATOR = null;
    public static final Boolean DEFAULT_HAS_DEEPLINK = null;
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean has_deeplink;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PageItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<PageItem> items;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.TagTab#ADAPTER", tag = 12)
    public final TagTab tag_entrance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String token;

    public static final class Builder extends Message.Builder<GetTabPageRes, Builder> {
        public boolean has_deeplink;
        public List<PageItem> items;
        public Page page;
        public Result result;
        public TagTab tag_entrance;
        public String token;

        public Builder() {
            this.items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTabPageRes build() {
            return new GetTabPageRes(this.result, this.page, this.token, this.items, Boolean.valueOf(this.has_deeplink), this.tag_entrance, super.buildUnknownFields());
        }

        public Builder has_deeplink(Boolean r1) {
            this.has_deeplink = r1.booleanValue();
            return this;
        }

        public Builder items(List<PageItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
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

        public Builder tag_entrance(TagTab r1) {
            this.tag_entrance = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTabPageRes> r0 = ProtoAdapter.newMessageAdapter(GetTabPageRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HAS_DEEPLINK = Boolean.FALSE;
    }

    public GetTabPageRes(Result r9, Page r10, String r11, List<PageItem> r12, Boolean r13, TagTab r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetTabPageRes(Result r2, Page r3, String r4, List<PageItem> r5, Boolean r6, TagTab r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.page = r3;
        this.token = r4;
        this.items = Internal.immutableCopyOf("items", r5);
        this.has_deeplink = r6;
        this.tag_entrance = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTabPageRes) == true) goto L8;
        return false;
    L8:
        GetTabPageRes r6 = (GetTabPageRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.page, r6.page) == false) goto L23;
        if (Internal.equals(this.token, r6.token) == false) goto L23;
        if (this.items.equals(r6.items) == false) goto L23;
        if (Internal.equals(this.has_deeplink, r6.has_deeplink) == false) goto L23;
        if (Internal.equals(this.tag_entrance, r6.tag_entrance) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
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
        String r9 = this.token;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.items.hashCode()) * 37;
        Boolean r12 = this.has_deeplink;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        TagTab r15 = this.tag_entrance;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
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
        r0.token = this.token;
        r0.items = Internal.copyOf(this.items);
        r0.has_deeplink = this.has_deeplink.booleanValue();
        r0.tag_entrance = this.tag_entrance;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
