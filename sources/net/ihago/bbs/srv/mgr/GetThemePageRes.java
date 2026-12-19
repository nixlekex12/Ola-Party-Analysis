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
import net.ihago.base.tag.Tag;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetThemePageRes extends AndroidMessage<GetThemePageRes, Builder> {
    public static final ProtoAdapter<GetThemePageRes> ADAPTER = null;
    public static final Parcelable.Creator<GetThemePageRes> CREATOR = null;
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.TagDynamic#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<TagDynamic> dynamic;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.base.tag.Tag#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<Tag> tags;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.ThemeItem#ADAPTER", tag = 10)
    public final ThemeItem theme;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String token;

    public static final class Builder extends Message.Builder<GetThemePageRes, Builder> {
        public List<TagDynamic> dynamic;
        public Page page;
        public Result result;
        public List<Tag> tags;
        public ThemeItem theme;
        public String token;

        public Builder() {
            this.tags = Internal.newMutableList();
            this.dynamic = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetThemePageRes build() {
            return new GetThemePageRes(this.result, this.page, this.theme, this.tags, this.dynamic, this.token, super.buildUnknownFields());
        }

        public Builder dynamic(List<TagDynamic> r1) {
            Internal.checkElementsNotNull(r1);
            this.dynamic = r1;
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

        public Builder tags(List<Tag> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }

        public Builder theme(ThemeItem r1) {
            this.theme = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetThemePageRes> r0 = ProtoAdapter.newMessageAdapter(GetThemePageRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetThemePageRes(Result r9, Page r10, ThemeItem r11, List<Tag> r12, List<TagDynamic> r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetThemePageRes(Result r2, Page r3, ThemeItem r4, List<Tag> r5, List<TagDynamic> r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.page = r3;
        this.theme = r4;
        this.tags = Internal.immutableCopyOf("tags", r5);
        this.dynamic = Internal.immutableCopyOf("dynamic", r6);
        this.token = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetThemePageRes) == true) goto L8;
        return false;
    L8:
        GetThemePageRes r6 = (GetThemePageRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.page, r6.page) == false) goto L23;
        if (Internal.equals(this.theme, r6.theme) == false) goto L23;
        if (this.tags.equals(r6.tags) == false) goto L23;
        if (this.dynamic.equals(r6.dynamic) == false) goto L23;
        if (Internal.equals(this.token, r6.token) == false) goto L23;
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
        ThemeItem r9 = this.theme;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((((r8 + r10) * 37) + this.tags.hashCode()) * 37) + this.dynamic.hashCode()) * 37;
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
        r0.theme = this.theme;
        r0.tags = Internal.copyOf(this.tags);
        r0.dynamic = Internal.copyOf(this.dynamic);
        r0.token = this.token;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
