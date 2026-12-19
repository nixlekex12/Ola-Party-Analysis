package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import net.ihago.base.tag.Tag;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ListHomePageTagRes extends AndroidMessage<ListHomePageTagRes, Builder> {
    public static final ProtoAdapter<ListHomePageTagRes> ADAPTER = null;
    public static final Parcelable.Creator<ListHomePageTagRes> CREATOR = null;
    public static final Integer DEFAULT_BBS_HOME_ADJUST_AB = null;
    public static final String DEFAULT_TITLE = "";
    public static final Long DEFAULT_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public final Integer bbs_home_adjust_ab;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.HomePageTagItem#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<HomePageTagItem> items;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.base.tag.Tag#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<Tag> tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long total;

    public static final class Builder extends Message.Builder<ListHomePageTagRes, Builder> {
        public int bbs_home_adjust_ab;
        public List<HomePageTagItem> items;
        public Result result;
        public List<Tag> tags;
        public String title;
        public long total;

        public Builder() {
            this.tags = Internal.newMutableList();
            this.items = Internal.newMutableList();
        }

        public Builder bbs_home_adjust_ab(Integer r1) {
            this.bbs_home_adjust_ab = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListHomePageTagRes build() {
            return new ListHomePageTagRes(this.result, this.tags, this.title, Long.valueOf(this.total), Integer.valueOf(this.bbs_home_adjust_ab), this.items, super.buildUnknownFields());
        }

        public Builder items(List<HomePageTagItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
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

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }

        public Builder total(Long r3) {
            this.total = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ListHomePageTagRes> r0 = ProtoAdapter.newMessageAdapter(ListHomePageTagRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOTAL = 0L;
        DEFAULT_BBS_HOME_ADJUST_AB = 0;
    }

    public ListHomePageTagRes(Result r9, List<Tag> r10, String r11, Long r12, Integer r13, List<HomePageTagItem> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ListHomePageTagRes(Result r2, List<Tag> r3, String r4, Long r5, Integer r6, List<HomePageTagItem> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.tags = Internal.immutableCopyOf("tags", r3);
        this.title = r4;
        this.total = r5;
        this.bbs_home_adjust_ab = r6;
        this.items = Internal.immutableCopyOf("items", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListHomePageTagRes) == true) goto L8;
        return false;
    L8:
        ListHomePageTagRes r6 = (ListHomePageTagRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (this.tags.equals(r6.tags) == false) goto L23;
        if (Internal.equals(this.title, r6.title) == false) goto L23;
        if (Internal.equals(this.total, r6.total) == false) goto L23;
        if (Internal.equals(this.bbs_home_adjust_ab, r6.bbs_home_adjust_ab) == false) goto L23;
        if (this.items.equals(r6.items) == false) goto L23;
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
        int r5 = (((r1 + r4) * 37) + this.tags.hashCode()) * 37;
        String r6 = this.title;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.total;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.bbs_home_adjust_ab;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.items.hashCode();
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
        r0.tags = Internal.copyOf(this.tags);
        r0.title = this.title;
        r0.total = this.total.longValue();
        r0.bbs_home_adjust_ab = this.bbs_home_adjust_ab.intValue();
        r0.items = Internal.copyOf(this.items);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
