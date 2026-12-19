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
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public final class DiscoverPeopleRes extends AndroidMessage<DiscoverPeopleRes, Builder> {
    public static final ProtoAdapter<DiscoverPeopleRes> ADAPTER = null;
    public static final Parcelable.Creator<DiscoverPeopleRes> CREATOR = null;
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.CityTab#ADAPTER", tag = 30)
    public final CityTab city_tab;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.MakeFriendsBCTab#ADAPTER", tag = TJ.FLAG_FORCESSE2)
    public final MakeFriendsBCTab make_friends_bc_tab;

    @WireField(adapter = "common.Page#ADAPTER", tag = 12)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.SelfieTagTab#ADAPTER", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final SelfieTagTab tag_tab;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String token;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.DiscoverUser#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<DiscoverUser> users;

    public static final class Builder extends Message.Builder<DiscoverPeopleRes, Builder> {
        public CityTab city_tab;
        public MakeFriendsBCTab make_friends_bc_tab;
        public Page page;
        public Result result;
        public SelfieTagTab tag_tab;
        public String token;
        public List<DiscoverUser> users;

        public Builder() {
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DiscoverPeopleRes build() {
            return new DiscoverPeopleRes(this.result, this.users, this.page, this.token, this.city_tab, this.tag_tab, this.make_friends_bc_tab, super.buildUnknownFields());
        }

        public Builder city_tab(CityTab r1) {
            this.city_tab = r1;
            return this;
        }

        public Builder make_friends_bc_tab(MakeFriendsBCTab r1) {
            this.make_friends_bc_tab = r1;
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

        public Builder tag_tab(SelfieTagTab r1) {
            this.tag_tab = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }

        public Builder users(List<DiscoverUser> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<DiscoverPeopleRes> r0 = ProtoAdapter.newMessageAdapter(DiscoverPeopleRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public DiscoverPeopleRes(Result r10, List<DiscoverUser> r11, Page r12, String r13, CityTab r14, SelfieTagTab r15, MakeFriendsBCTab r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public DiscoverPeopleRes(Result r2, List<DiscoverUser> r3, Page r4, String r5, CityTab r6, SelfieTagTab r7, MakeFriendsBCTab r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.users = Internal.immutableCopyOf("users", r3);
        this.page = r4;
        this.token = r5;
        this.city_tab = r6;
        this.tag_tab = r7;
        this.make_friends_bc_tab = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DiscoverPeopleRes) == true) goto L8;
        return false;
    L8:
        DiscoverPeopleRes r6 = (DiscoverPeopleRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (this.users.equals(r6.users) == false) goto L25;
        if (Internal.equals(this.page, r6.page) == false) goto L25;
        if (Internal.equals(this.token, r6.token) == false) goto L25;
        if (Internal.equals(this.city_tab, r6.city_tab) == false) goto L25;
        if (Internal.equals(this.tag_tab, r6.tag_tab) == false) goto L25;
        if (Internal.equals(this.make_friends_bc_tab, r6.make_friends_bc_tab) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.users.hashCode()) * 37;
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
        CityTab r12 = this.city_tab;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        SelfieTagTab r15 = this.tag_tab;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        MakeFriendsBCTab r18 = this.make_friends_bc_tab;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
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
        r0.users = Internal.copyOf(this.users);
        r0.page = this.page;
        r0.token = this.token;
        r0.city_tab = this.city_tab;
        r0.tag_tab = this.tag_tab;
        r0.make_friends_bc_tab = this.make_friends_bc_tab;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
