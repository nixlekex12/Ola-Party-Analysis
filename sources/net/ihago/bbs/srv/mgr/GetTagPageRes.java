package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import biz.UserInfo;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Page;
import common.Result;
import java.util.List;
import net.ihago.base.tag.Tag;
import net.ihago.bbs.srv.game.UserData;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetTagPageRes extends AndroidMessage<GetTagPageRes, Builder> {
    public static final ProtoAdapter<GetTagPageRes> ADAPTER = null;
    public static final Parcelable.Creator<GetTagPageRes> CREATOR = null;
    public static final Integer DEFAULT_NEWPOSTCOUNT = null;
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.Activity#ADAPTER", tag = 21)
    public final Activity activity_info;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final List<UserInfo> admins;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.Contributor#ADAPTER", label = WireField.Label.REPEATED, tag = 23)
    public final List<Contributor> contributors;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.TagDynamic#ADAPTER", tag = 11)
    public final TagDynamic dynamic;

    @WireField(adapter = "net.ihago.bbs.srv.game.UserData#ADAPTER", label = WireField.Label.REPEATED, tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final List<UserData> game_rank;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PageItem#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<PageItem> items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer newPostCount;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PageItem#ADAPTER", label = WireField.Label.REPEATED, tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final List<PageItem> recc;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.base.tag.Tag#ADAPTER", tag = 10)
    public final Tag tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final List<Integer> tag_types;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String token;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.Channel#ADAPTER", tag = 24)
    public final Channel top_channel;

    public static final class Builder extends Message.Builder<GetTagPageRes, Builder> {
        public Activity activity_info;
        public List<UserInfo> admins;
        public List<Contributor> contributors;
        public TagDynamic dynamic;
        public List<UserData> game_rank;
        public List<PageItem> items;
        public int newPostCount;
        public Page page;
        public List<PageItem> recc;
        public Result result;
        public Tag tag;
        public List<Integer> tag_types;
        public String token;
        public Channel top_channel;

        public Builder() {
            this.items = Internal.newMutableList();
            this.game_rank = Internal.newMutableList();
            this.contributors = Internal.newMutableList();
            this.recc = Internal.newMutableList();
            this.admins = Internal.newMutableList();
            this.tag_types = Internal.newMutableList();
        }

        public Builder activity_info(Activity r1) {
            this.activity_info = r1;
            return this;
        }

        public Builder admins(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.admins = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTagPageRes build() {
            return new GetTagPageRes(this.result, this.page, this.token, this.tag, this.dynamic, Integer.valueOf(this.newPostCount), this.items, this.activity_info, this.game_rank, this.contributors, this.top_channel, this.recc, this.admins, this.tag_types, super.buildUnknownFields());
        }

        public Builder contributors(List<Contributor> r1) {
            Internal.checkElementsNotNull(r1);
            this.contributors = r1;
            return this;
        }

        public Builder dynamic(TagDynamic r1) {
            this.dynamic = r1;
            return this;
        }

        public Builder game_rank(List<UserData> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_rank = r1;
            return this;
        }

        public Builder items(List<PageItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
            return this;
        }

        public Builder newPostCount(Integer r1) {
            this.newPostCount = r1.intValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder recc(List<PageItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.recc = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tag(Tag r1) {
            this.tag = r1;
            return this;
        }

        public Builder tag_types(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.tag_types = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }

        public Builder top_channel(Channel r1) {
            this.top_channel = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTagPageRes> r0 = ProtoAdapter.newMessageAdapter(GetTagPageRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NEWPOSTCOUNT = 0;
    }

    public GetTagPageRes(Result r17, Page r18, String r19, Tag r20, TagDynamic r21, Integer r22, List<PageItem> r23, Activity r24, List<UserData> r25, List<Contributor> r26, Channel r27, List<PageItem> r28, List<UserInfo> r29, List<Integer> r30) {
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, ByteString.EMPTY);
    }

    public GetTagPageRes(Result r4, Page r5, String r6, Tag r7, TagDynamic r8, Integer r9, List<PageItem> r10, Activity r11, List<UserData> r12, List<Contributor> r13, Channel r14, List<PageItem> r15, List<UserInfo> r16, List<Integer> r17, ByteString r18) {
        super(ADAPTER, r18);
        this.result = r4;
        this.page = r5;
        this.token = r6;
        this.tag = r7;
        this.dynamic = r8;
        this.newPostCount = r9;
        this.items = Internal.immutableCopyOf("items", r10);
        this.activity_info = r11;
        this.game_rank = Internal.immutableCopyOf("game_rank", r12);
        this.contributors = Internal.immutableCopyOf("contributors", r13);
        this.top_channel = r14;
        this.recc = Internal.immutableCopyOf("recc", r15);
        this.admins = Internal.immutableCopyOf("admins", r16);
        this.tag_types = Internal.immutableCopyOf("tag_types", r17);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTagPageRes) == true) goto L8;
        return false;
    L8:
        GetTagPageRes r6 = (GetTagPageRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L39:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L39;
        if (Internal.equals(this.page, r6.page) == false) goto L39;
        if (Internal.equals(this.token, r6.token) == false) goto L39;
        if (Internal.equals(this.tag, r6.tag) == false) goto L39;
        if (Internal.equals(this.dynamic, r6.dynamic) == false) goto L39;
        if (Internal.equals(this.newPostCount, r6.newPostCount) == false) goto L39;
        if (this.items.equals(r6.items) == false) goto L39;
        if (Internal.equals(this.activity_info, r6.activity_info) == false) goto L39;
        if (this.game_rank.equals(r6.game_rank) == false) goto L39;
        if (this.contributors.equals(r6.contributors) == false) goto L39;
        if (Internal.equals(this.top_channel, r6.top_channel) == false) goto L39;
        if (this.recc.equals(r6.recc) == false) goto L39;
        if (this.admins.equals(r6.admins) == false) goto L39;
        if (this.tag_types.equals(r6.tag_types) == false) goto L39;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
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
        int r11 = (r8 + r10) * 37;
        Tag r12 = this.tag;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        TagDynamic r15 = this.dynamic;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.newPostCount;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.items.hashCode()) * 37;
        Activity r21 = this.activity_info;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((((r20 + r22) * 37) + this.game_rank.hashCode()) * 37) + this.contributors.hashCode()) * 37;
        Channel r24 = this.top_channel;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = ((((((r23 + r3) * 37) + this.recc.hashCode()) * 37) + this.admins.hashCode()) * 37) + this.tag_types.hashCode();
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L37:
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
        r0.tag = this.tag;
        r0.dynamic = this.dynamic;
        r0.newPostCount = this.newPostCount.intValue();
        r0.items = Internal.copyOf(this.items);
        r0.activity_info = this.activity_info;
        r0.game_rank = Internal.copyOf(this.game_rank);
        r0.contributors = Internal.copyOf(this.contributors);
        r0.top_channel = this.top_channel;
        r0.recc = Internal.copyOf(this.recc);
        r0.admins = Internal.copyOf(this.admins);
        r0.tag_types = Internal.copyOf(this.tag_types);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
