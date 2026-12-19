package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetThemeConfigRes extends AndroidMessage<GetThemeConfigRes, Builder> {
    public static final ProtoAdapter<GetThemeConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetThemeConfigRes> CREATOR = null;
    public static final Long DEFAULT_CNT_ADD_LAST_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long cnt_add_last_time;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.CoThemeEntranceConf#ADAPTER", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final CoThemeEntranceConf co_theme_entrance_conf;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.CoThemeInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 41)
    public final List<CoThemeInfo> co_theme_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 12)
    public final List<Long> left_counts;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.ThemeCntInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 21)
    public final List<ThemeCntInfo> theme_cnt_infos;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.ThemeInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<ThemeInfo> theme_infos;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.ThemeLevel#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<ThemeLevel> theme_levels;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.ThemeProgress#ADAPTER", label = WireField.Label.REPEATED, tag = 14)
    public final List<ThemeProgress> theme_progresses;

    public static final class Builder extends Message.Builder<GetThemeConfigRes, Builder> {
        public long cnt_add_last_time;
        public CoThemeEntranceConf co_theme_entrance_conf;
        public List<CoThemeInfo> co_theme_infos;
        public List<Long> left_counts;
        public Result result;
        public List<ThemeCntInfo> theme_cnt_infos;
        public List<ThemeInfo> theme_infos;
        public List<ThemeLevel> theme_levels;
        public List<ThemeProgress> theme_progresses;

        public Builder() {
            this.theme_infos = Internal.newMutableList();
            this.theme_levels = Internal.newMutableList();
            this.left_counts = Internal.newMutableList();
            this.theme_progresses = Internal.newMutableList();
            this.theme_cnt_infos = Internal.newMutableList();
            this.co_theme_infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetThemeConfigRes build() {
            return new GetThemeConfigRes(this.result, this.theme_infos, this.theme_levels, this.left_counts, Long.valueOf(this.cnt_add_last_time), this.theme_progresses, this.theme_cnt_infos, this.co_theme_entrance_conf, this.co_theme_infos, super.buildUnknownFields());
        }

        public Builder cnt_add_last_time(Long r3) {
            this.cnt_add_last_time = r3.longValue();
            return this;
        }

        public Builder co_theme_entrance_conf(CoThemeEntranceConf r1) {
            this.co_theme_entrance_conf = r1;
            return this;
        }

        public Builder co_theme_infos(List<CoThemeInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.co_theme_infos = r1;
            return this;
        }

        public Builder left_counts(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.left_counts = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder theme_cnt_infos(List<ThemeCntInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.theme_cnt_infos = r1;
            return this;
        }

        public Builder theme_infos(List<ThemeInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.theme_infos = r1;
            return this;
        }

        public Builder theme_levels(List<ThemeLevel> r1) {
            Internal.checkElementsNotNull(r1);
            this.theme_levels = r1;
            return this;
        }

        public Builder theme_progresses(List<ThemeProgress> r1) {
            Internal.checkElementsNotNull(r1);
            this.theme_progresses = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetThemeConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetThemeConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CNT_ADD_LAST_TIME = 0L;
    }

    public GetThemeConfigRes(Result r12, List<ThemeInfo> r13, List<ThemeLevel> r14, List<Long> r15, Long r16, List<ThemeProgress> r17, List<ThemeCntInfo> r18, CoThemeEntranceConf r19, List<CoThemeInfo> r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public GetThemeConfigRes(Result r2, List<ThemeInfo> r3, List<ThemeLevel> r4, List<Long> r5, Long r6, List<ThemeProgress> r7, List<ThemeCntInfo> r8, CoThemeEntranceConf r9, List<CoThemeInfo> r10, ByteString r11) {
        super(ADAPTER, r11);
        this.result = r2;
        this.theme_infos = Internal.immutableCopyOf("theme_infos", r3);
        this.theme_levels = Internal.immutableCopyOf("theme_levels", r4);
        this.left_counts = Internal.immutableCopyOf("left_counts", r5);
        this.cnt_add_last_time = r6;
        this.theme_progresses = Internal.immutableCopyOf("theme_progresses", r7);
        this.theme_cnt_infos = Internal.immutableCopyOf("theme_cnt_infos", r8);
        this.co_theme_entrance_conf = r9;
        this.co_theme_infos = Internal.immutableCopyOf("co_theme_infos", r10);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetThemeConfigRes) == true) goto L8;
        return false;
    L8:
        GetThemeConfigRes r6 = (GetThemeConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L29;
        if (this.theme_infos.equals(r6.theme_infos) == false) goto L29;
        if (this.theme_levels.equals(r6.theme_levels) == false) goto L29;
        if (this.left_counts.equals(r6.left_counts) == false) goto L29;
        if (Internal.equals(this.cnt_add_last_time, r6.cnt_add_last_time) == false) goto L29;
        if (this.theme_progresses.equals(r6.theme_progresses) == false) goto L29;
        if (this.theme_cnt_infos.equals(r6.theme_cnt_infos) == false) goto L29;
        if (Internal.equals(this.co_theme_entrance_conf, r6.co_theme_entrance_conf) == false) goto L29;
        if (this.co_theme_infos.equals(r6.co_theme_infos) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((((r1 + r4) * 37) + this.theme_infos.hashCode()) * 37) + this.theme_levels.hashCode()) * 37) + this.left_counts.hashCode()) * 37;
        Long r6 = this.cnt_add_last_time;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((r5 + r7) * 37) + this.theme_progresses.hashCode()) * 37) + this.theme_cnt_infos.hashCode()) * 37;
        CoThemeEntranceConf r9 = this.co_theme_entrance_conf;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.co_theme_infos.hashCode();
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.theme_infos = Internal.copyOf(this.theme_infos);
        r0.theme_levels = Internal.copyOf(this.theme_levels);
        r0.left_counts = Internal.copyOf(this.left_counts);
        r0.cnt_add_last_time = this.cnt_add_last_time.longValue();
        r0.theme_progresses = Internal.copyOf(this.theme_progresses);
        r0.theme_cnt_infos = Internal.copyOf(this.theme_cnt_infos);
        r0.co_theme_entrance_conf = this.co_theme_entrance_conf;
        r0.co_theme_infos = Internal.copyOf(this.co_theme_infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
