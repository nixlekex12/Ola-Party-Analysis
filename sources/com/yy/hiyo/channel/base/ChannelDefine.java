package com.yy.hiyo.channel.base;

import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ChannelDefine {
    public static boolean a;
    public static final int b = 0;
    public static final int c = 0;
    public static final int d = 0;
    public static final List<Integer> e = null;
    public static final List<Integer> f = null;
    public static final List<Integer> g = null;

    @Retention(RetentionPolicy.SOURCE)
    public @interface BannnedReason {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChannelBGMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChannelEnterMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChannelExitType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChannelHierarchy {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChannelJoinMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChannelLockEnterMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChannelMsgSource {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChannelPostOperRole {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChannelPostSyncContent {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChannelPostSyncRole {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChannelPrivacyType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChannelRealType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChannelShowPermit {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChannelSource {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChannelToastMsgFrom {
    }

    @Retention(RetentionPolicy.SOURCE)
    @Deprecated
    public @interface ChannelType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChannelVoiceEnterMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface CimSourceName {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface EnterKtvPlayerFrom {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface GameChannelMsgFrom {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface GameInviteCancelType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface GroupHolderMsgType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface GroupSpeakMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface GuestSpeakPermitBitmask {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface InviteJoinMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface JoinFrom {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface LabelTip {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MemberMsgRecvMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MsgFlag {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MsgState {
    }

    @Retention(RetentionPolicy.SOURCE)
    @Deprecated
    public @interface MsgType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface OpenVoiceChatMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface PluginMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RequestPermissionMsgType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RoomShowType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ShareMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Source {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface SubPage {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface UserRole {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface WithDrawType {
    }

    static {
        a = !com.yy.base.g.f;
        b = w0.d(90.0f);
        c = w0.d(160.0f);
        d = w0.d(230.0f);
        e = Arrays.asList(new Integer[]{11, 12, 100, 101, 100, Integer.valueOf(CrashConfig.DEFAULT_MAX_NO_OF_LINES), 300, Integer.valueOf(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY), 103});
        f = Arrays.asList(new Integer[]{10, 11, 12, 13, 15, Integer.valueOf(CrashConfig.DEFAULT_MAX_NO_OF_LINES), 300, 400, Integer.valueOf(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)});
        g = Arrays.asList(new Integer[]{10, 11, 13, 12, Integer.valueOf(CrashConfig.DEFAULT_MAX_NO_OF_LINES), 300, 15, 14, 400, Integer.valueOf(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)});
    }

    public static boolean a(int r1) {
        if (r1 != 19) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean b(int r1) {
        if (r1 == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public static boolean c(int r1) {
        if (r1 != 11) goto L5;
    L14:
        return true;
    L5:
        if (r1 == 13) goto L14;
        if (r1 == 300) goto L14;
        if (r1 == 400) goto L14;
        if (r1 == 102) goto L14;
        return false;
    }

    public static boolean d(String r1) {
        if (p1.m("hago.channel", r1) == false) goto L5;
    L8:
        return true;
    L5:
        if (p1.m("", r1) == true) goto L8;
        return false;
    }

    public static boolean e(int r1) {
        if (r1 != 101) goto L5;
    L20:
        return true;
    L5:
        if (r1 == 100) goto L20;
        if (r1 == 200) goto L20;
        if (r1 == 300) goto L20;
        if (r1 == 400) goto L20;
        if (r1 == 102) goto L20;
        if (r1 == 103) goto L20;
        if (r1 == 104) goto L20;
        return false;
    }

    public static boolean f(int r1) {
        if (g(r1) == true) goto L5;
    L7:
        return false;
    L5:
        if (j(r1) == true) goto L7;
        return true;
    }

    public static boolean g(int r1) {
        if (r1 != 11) goto L5;
    L22:
        return true;
    L5:
        if (r1 == 12) goto L22;
        if (r1 == 13) goto L22;
        if (r1 == 21) goto L22;
        if (r1 == 14) goto L22;
        if (r1 == 16) goto L22;
        if (r1 == 18) goto L22;
        if (e(r1) == true) goto L22;
        if (r1 == 22) goto L22;
        return false;
    }

    public static boolean h(int r1) {
        if (r1 != 11) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean i(int r1) {
        if (r1 != 14) goto L5;
    L8:
        return true;
    L5:
        if (r1 == 15) goto L8;
        return false;
    }

    public static boolean j(int r1) {
        if (r1 != 11) goto L5;
    L20:
        return true;
    L5:
        if (r1 == 12) goto L20;
        if (r1 == 13) goto L20;
        if (r1 == 21) goto L20;
        if (r1 == 101) goto L20;
        if (r1 == 14) goto L20;
        if (r1 == 15) goto L20;
        if (r1 == 22) goto L20;
        return false;
    }

    public static boolean k(int r1) {
        if (r1 != 15) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean l(int r1) {
        if (r1 != 10) goto L5;
    L38:
        return true;
    L5:
        if (r1 == 11) goto L38;
        if (r1 == 12) goto L38;
        if (r1 == 13) goto L38;
        if (r1 == 18) goto L38;
        if (r1 == 101) goto L38;
        if (r1 == 100) goto L38;
        if (r1 == 200) goto L38;
        if (r1 == 300) goto L38;
        if (r1 == 400) goto L38;
        if (r1 == 102) goto L38;
        if (r1 == 21) goto L38;
        if (r1 == 16) goto L38;
        if (r1 == 17) goto L38;
        if (r1 == 22) goto L38;
        if (r1 == 103) goto L38;
        if (r1 == 104) goto L38;
        return false;
    }

    public static boolean m(int r1) {
        if (r1 != 11) goto L5;
    L26:
        return true;
    L5:
        if (r1 == 13) goto L26;
        if (r1 == 21) goto L26;
        if (r1 == 100) goto L26;
        if (r1 == 10) goto L26;
        if (r1 == 300) goto L26;
        if (r1 == 400) goto L26;
        if (r1 == 103) goto L26;
        if (r1 == 104) goto L26;
        if (r1 == 102) goto L26;
        if (r1 == 22) goto L26;
        return false;
    }

    public static boolean n(int r1) {
        if (r1 != 14) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean o(int r1) {
        if (r1 != 10) goto L5;
    L26:
        return true;
    L5:
        if (r1 == 11) goto L26;
        if (r1 == 12) goto L26;
        if (r1 == 13) goto L26;
        if (r1 == 15) goto L26;
        if (r1 == 200) goto L26;
        if (r1 == 300) goto L26;
        if (r1 == 400) goto L26;
        if (r1 == 102) goto L26;
        if (r1 == 103) goto L26;
        if (r1 == 104) goto L26;
        return false;
    }

    public static boolean p(int r1) {
        if (r1 != 10) goto L5;
    L26:
        return true;
    L5:
        if (r1 == 11) goto L26;
        if (r1 == 12) goto L26;
        if (r1 == 13) goto L26;
        if (r1 == 16) goto L26;
        if (r1 == 17) goto L26;
        if (r1 == 101) goto L26;
        if (r1 == 100) goto L26;
        if (r1 == 200) goto L26;
        if (r1 == 300) goto L26;
        if (r1 == 102) goto L26;
        return false;
    }
}
