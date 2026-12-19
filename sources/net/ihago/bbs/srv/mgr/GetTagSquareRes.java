package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import net.ihago.base.tag.Tag;
import okio.ByteString;
import pageitem.Banner;

/* JADX INFO: loaded from: classes10.dex */
public final class GetTagSquareRes extends AndroidMessage<GetTagSquareRes, Builder> {
    public static final ProtoAdapter<GetTagSquareRes> ADAPTER = null;
    public static final Parcelable.Creator<GetTagSquareRes> CREATOR = null;
    public static final Boolean DEFAULT_RED_NODE = null;
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "pageitem.Banner#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<Banner> banner;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.LabelTab#ADAPTER", label = WireField.Label.REPEATED, tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final List<LabelTab> label_tab_list;

    @WireField(adapter = "net.ihago.base.tag.Tag#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<Tag> list;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean red_node;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 30)
    public final List<Integer> tab_type_list;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.ThemeItem#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<ThemeItem> theme_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String token;

    public static final class Builder extends Message.Builder<GetTagSquareRes, Builder> {
        public List<Banner> banner;
        public List<LabelTab> label_tab_list;
        public List<Tag> list;
        public Page page;
        public boolean red_node;
        public Result result;
        public List<Integer> tab_type_list;
        public List<ThemeItem> theme_list;
        public String token;

        public Builder() {
            this.list = Internal.newMutableList();
            this.theme_list = Internal.newMutableList();
            this.banner = Internal.newMutableList();
            this.tab_type_list = Internal.newMutableList();
            this.label_tab_list = Internal.newMutableList();
        }

        public Builder banner(List<Banner> r1) {
            Internal.checkElementsNotNull(r1);
            this.banner = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTagSquareRes build() {
            return new GetTagSquareRes(this.result, this.page, this.list, this.theme_list, Boolean.valueOf(this.red_node), this.token, this.banner, this.tab_type_list, this.label_tab_list, super.buildUnknownFields());
        }

        public Builder label_tab_list(List<LabelTab> r1) {
            Internal.checkElementsNotNull(r1);
            this.label_tab_list = r1;
            return this;
        }

        public Builder list(List<Tag> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder red_node(Boolean r1) {
            this.red_node = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tab_type_list(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.tab_type_list = r1;
            return this;
        }

        public Builder theme_list(List<ThemeItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.theme_list = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTagSquareRes> r0 = ProtoAdapter.newMessageAdapter(GetTagSquareRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RED_NODE = Boolean.FALSE;
    }

    public GetTagSquareRes(Result r12, Page r13, List<Tag> r14, List<ThemeItem> r15, Boolean r16, String r17, List<Banner> r18, List<Integer> r19, List<LabelTab> r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public GetTagSquareRes(Result r2, Page r3, List<Tag> r4, List<ThemeItem> r5, Boolean r6, String r7, List<Banner> r8, List<Integer> r9, List<LabelTab> r10, ByteString r11) {
        super(ADAPTER, r11);
        this.result = r2;
        this.page = r3;
        this.list = Internal.immutableCopyOf("list", r4);
        this.theme_list = Internal.immutableCopyOf("theme_list", r5);
        this.red_node = r6;
        this.token = r7;
        this.banner = Internal.immutableCopyOf("banner", r8);
        this.tab_type_list = Internal.immutableCopyOf("tab_type_list", r9);
        this.label_tab_list = Internal.immutableCopyOf("label_tab_list", r10);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTagSquareRes) == true) goto L8;
        return false;
    L8:
        GetTagSquareRes r6 = (GetTagSquareRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L29;
        if (Internal.equals(this.page, r6.page) == false) goto L29;
        if (this.list.equals(r6.list) == false) goto L29;
        if (this.theme_list.equals(r6.theme_list) == false) goto L29;
        if (Internal.equals(this.red_node, r6.red_node) == false) goto L29;
        if (Internal.equals(this.token, r6.token) == false) goto L29;
        if (this.banner.equals(r6.banner) == false) goto L29;
        if (this.tab_type_list.equals(r6.tab_type_list) == false) goto L29;
        if (this.label_tab_list.equals(r6.label_tab_list) == false) goto L29;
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
        int r8 = (((((r5 + r7) * 37) + this.list.hashCode()) * 37) + this.theme_list.hashCode()) * 37;
        Boolean r9 = this.red_node;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.token;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((((((r11 + r3) * 37) + this.banner.hashCode()) * 37) + this.tab_type_list.hashCode()) * 37) + this.label_tab_list.hashCode();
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
        r0.list = Internal.copyOf(this.list);
        r0.theme_list = Internal.copyOf(this.theme_list);
        r0.red_node = this.red_node.booleanValue();
        r0.token = this.token;
        r0.banner = Internal.copyOf(this.banner);
        r0.tab_type_list = Internal.copyOf(this.tab_type_list);
        r0.label_tab_list = Internal.copyOf(this.label_tab_list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
