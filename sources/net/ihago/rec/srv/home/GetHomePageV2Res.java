package net.ihago.rec.srv.home;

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
public final class GetHomePageV2Res extends AndroidMessage<GetHomePageV2Res, Builder> {
    public static final ProtoAdapter<GetHomePageV2Res> ADAPTER = null;
    public static final Parcelable.Creator<GetHomePageV2Res> CREATOR = null;
    public static final Integer DEFAULT_GAMEGROUP = null;
    public static final String DEFAULT_GAMELANG = "";
    public static final String DEFAULT_NEW_ALGO_TOKEN = "";
    public static final String DEFAULT_TOKEN = "";
    public static final Long DEFAULT_TOTALVER = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer GameGroup;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String GameLang;

    @WireField(adapter = "net.ihago.rec.srv.home.HomeEntranceStatic#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<HomeEntranceStatic> HEStatic;

    @WireField(adapter = "net.ihago.rec.srv.home.TabStatic#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<TabStatic> TStatics;

    @WireField(adapter = "net.ihago.rec.srv.home.Tab#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<Tab> Tabs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String Token;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String new_algo_token;

    @WireField(adapter = "common.Page#ADAPTER", tag = 10)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long totalVer;

    public static final class Builder extends Message.Builder<GetHomePageV2Res, Builder> {
        public int GameGroup;
        public String GameLang;
        public List<HomeEntranceStatic> HEStatic;
        public List<TabStatic> TStatics;
        public List<Tab> Tabs;
        public String Token;
        public String new_algo_token;
        public Page page;
        public Result result;
        public long totalVer;

        public Builder() {
            this.HEStatic = Internal.newMutableList();
            this.TStatics = Internal.newMutableList();
            this.Tabs = Internal.newMutableList();
        }

        public Builder GameGroup(Integer r1) {
            this.GameGroup = r1.intValue();
            return this;
        }

        public Builder GameLang(String r1) {
            this.GameLang = r1;
            return this;
        }

        public Builder HEStatic(List<HomeEntranceStatic> r1) {
            Internal.checkElementsNotNull(r1);
            this.HEStatic = r1;
            return this;
        }

        public Builder TStatics(List<TabStatic> r1) {
            Internal.checkElementsNotNull(r1);
            this.TStatics = r1;
            return this;
        }

        public Builder Tabs(List<Tab> r1) {
            Internal.checkElementsNotNull(r1);
            this.Tabs = r1;
            return this;
        }

        public Builder Token(String r1) {
            this.Token = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetHomePageV2Res build() {
            return new GetHomePageV2Res(this.result, this.HEStatic, this.TStatics, this.Tabs, this.Token, this.GameLang, Integer.valueOf(this.GameGroup), Long.valueOf(this.totalVer), this.new_algo_token, this.page, super.buildUnknownFields());
        }

        public Builder new_algo_token(String r1) {
            this.new_algo_token = r1;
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

        public Builder totalVer(Long r3) {
            this.totalVer = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetHomePageV2Res> r0 = ProtoAdapter.newMessageAdapter(GetHomePageV2Res.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GAMEGROUP = 0;
        DEFAULT_TOTALVER = 0L;
    }

    public GetHomePageV2Res(Result r13, List<HomeEntranceStatic> r14, List<TabStatic> r15, List<Tab> r16, String r17, String r18, Integer r19, Long r20, String r21, Page r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public GetHomePageV2Res(Result r2, List<HomeEntranceStatic> r3, List<TabStatic> r4, List<Tab> r5, String r6, String r7, Integer r8, Long r9, String r10, Page r11, ByteString r12) {
        super(ADAPTER, r12);
        this.result = r2;
        this.HEStatic = Internal.immutableCopyOf("HEStatic", r3);
        this.TStatics = Internal.immutableCopyOf("TStatics", r4);
        this.Tabs = Internal.immutableCopyOf("Tabs", r5);
        this.Token = r6;
        this.GameLang = r7;
        this.GameGroup = r8;
        this.totalVer = r9;
        this.new_algo_token = r10;
        this.page = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetHomePageV2Res) == true) goto L8;
        return false;
    L8:
        GetHomePageV2Res r6 = (GetHomePageV2Res) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L31;
        if (this.HEStatic.equals(r6.HEStatic) == false) goto L31;
        if (this.TStatics.equals(r6.TStatics) == false) goto L31;
        if (this.Tabs.equals(r6.Tabs) == false) goto L31;
        if (Internal.equals(this.Token, r6.Token) == false) goto L31;
        if (Internal.equals(this.GameLang, r6.GameLang) == false) goto L31;
        if (Internal.equals(this.GameGroup, r6.GameGroup) == false) goto L31;
        if (Internal.equals(this.totalVer, r6.totalVer) == false) goto L31;
        if (Internal.equals(this.new_algo_token, r6.new_algo_token) == false) goto L31;
        if (Internal.equals(this.page, r6.page) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((((r1 + r4) * 37) + this.HEStatic.hashCode()) * 37) + this.TStatics.hashCode()) * 37) + this.Tabs.hashCode()) * 37;
        String r6 = this.Token;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.GameLang;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.GameGroup;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.totalVer;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.new_algo_token;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Page r21 = this.page;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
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
        r0.HEStatic = Internal.copyOf(this.HEStatic);
        r0.TStatics = Internal.copyOf(this.TStatics);
        r0.Tabs = Internal.copyOf(this.Tabs);
        r0.Token = this.Token;
        r0.GameLang = this.GameLang;
        r0.GameGroup = this.GameGroup.intValue();
        r0.totalVer = this.totalVer.longValue();
        r0.new_algo_token = this.new_algo_token;
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
