package kmm.com.hummer.im._internals.proto;

import com.facebook.ads.AdError;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.protobuf.ProtoNumber;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class ImProto {

    @NotNull
    public static final ImProto a = null;

    @Metadata
    public static final enum Action extends Enum<Action> {
        private static final /* synthetic */ Action[] $VALUES = null;
        public static final Action kAcceptAddBuddy = null;
        public static final Action kAddBuddy = null;
        public static final Action kAppSessionChat = null;
        public static final Action kBatchAppSessionChat = null;
        public static final Action kBatchNotify = null;
        public static final Action kBatchP2PChat = null;
        public static final Action kBroadCastAppSessionChat = null;
        public static final Action kBroadCastP2PChat = null;
        public static final Action kChatMessageModified = null;
        public static final Action kCreateGroup = null;
        public static final Action kDelBuddy = null;
        public static final Action kDelGroupMemberProperties = null;
        public static final Action kDelGroupProperties = null;
        public static final Action kDismissGroup = null;
        public static final Action kFanoutAppSessionChat = null;
        public static final Action kGetGroupList = null;
        public static final Action kGetGroupMembers = null;
        public static final Action kGroupChat = null;
        public static final Action kGroupNotify = null;
        public static final Action kInsertChatHistory = null;
        public static final Action kInviteToGroup = null;
        public static final Action kJoinGroup = null;
        public static final Action kKickOutOfGroup = null;
        public static final Action kListBuddy = null;
        public static final Action kLogin = null;
        public static final Action kLogout = null;
        public static final Action kModifyAppSessionChat = null;
        public static final Action kModifyGroupChat = null;
        public static final Action kModifyP2PChat = null;
        public static final Action kModifyP2PChatAttr = null;
        public static final Action kMsgNotify = null;
        public static final Action kMultiCastAppSessionChat = null;
        public static final Action kMultiCastP2PChat = null;
        public static final Action kNotifyAcceptAddBuddy = null;
        public static final Action kNotifyAddBuddy = null;
        public static final Action kNotifyAddGroupMembersResult = null;
        public static final Action kNotifyBlacklistAddedRequest = null;
        public static final Action kNotifyBlacklistRemovedRequest = null;
        public static final Action kNotifyBuddyAdded = null;
        public static final Action kNotifyBuddyDeleted = null;
        public static final Action kNotifyChatAttrChanged = null;
        public static final Action kNotifyChatDeleted = null;
        public static final Action kNotifyGroupCreated = null;
        public static final Action kNotifyGroupDismissed = null;
        public static final Action kNotifyGroupMemberPropertiesDeleted = null;
        public static final Action kNotifyGroupMemberPropertiesUpdated = null;
        public static final Action kNotifyGroupPropertiesDeleted = null;
        public static final Action kNotifyGroupPropertiesUpdated = null;
        public static final Action kNotifyInviteToGroupRequest = null;
        public static final Action kNotifyInviteToGroupResult = null;
        public static final Action kNotifyJoinGroupRequest = null;
        public static final Action kNotifyJoinGroupResult = null;
        public static final Action kNotifyNewChatAdded = null;
        public static final Action kNotifyQuitedGroup = null;
        public static final Action kNotifyRejectAddBuddy = null;
        public static final Action kNotifyRemoveGroupMembersResult = null;
        public static final Action kNotifySignalMessage = null;
        public static final Action kP2PChat = null;
        public static final Action kP2PNotify = null;
        public static final Action kPingOverTime = null;
        public static final Action kProcessInviteToGroup = null;
        public static final Action kProcessJoinGroup = null;
        public static final Action kPullInGroup = null;
        public static final Action kPullMsg = null;
        public static final Action kQueryGroupList = null;
        public static final Action kQueryGroupMembers = null;
        public static final Action kQuitGroup = null;
        public static final Action kReadP2PChat = null;
        public static final Action kRejectAddBuddy = null;
        public static final Action kReversePullMsg = null;
        public static final Action kRevokeAppSessionChat = null;
        public static final Action kRevokeGroupChat = null;
        public static final Action kRevokeP2PChat = null;
        public static final Action kSetGroupMemberProperties = null;
        public static final Action kSetGroupProperties = null;
        public static final Action kUnKnown = null;

        private static final /* synthetic */ Action[] $values() {
            return new Action[]{kUnKnown, kLogin, kLogout, kPingOverTime, kPullMsg, kReversePullMsg, kMsgNotify, kP2PChat, kGroupChat, kFanoutAppSessionChat, kRevokeAppSessionChat, kMultiCastAppSessionChat, kModifyAppSessionChat, kChatMessageModified, kBatchP2PChat, kMultiCastP2PChat, kBatchAppSessionChat, kBroadCastAppSessionChat, kBroadCastP2PChat, kInsertChatHistory, kAppSessionChat, kModifyP2PChat, kRevokeP2PChat, kModifyGroupChat, kRevokeGroupChat, kReadP2PChat, kModifyP2PChatAttr, kListBuddy, kAddBuddy, kAcceptAddBuddy, kRejectAddBuddy, kDelBuddy, kNotifyAddBuddy, kNotifyAcceptAddBuddy, kNotifyRejectAddBuddy, kNotifyBuddyAdded, kNotifyBuddyDeleted, kNotifyBlacklistAddedRequest, kNotifyBlacklistRemovedRequest, kCreateGroup, kDismissGroup, kJoinGroup, kProcessJoinGroup, kInviteToGroup, kProcessInviteToGroup, kPullInGroup, kQuitGroup, kKickOutOfGroup, kSetGroupProperties, kDelGroupProperties, kSetGroupMemberProperties, kDelGroupMemberProperties, kQueryGroupList, kGetGroupList, kQueryGroupMembers, kGetGroupMembers, kNotifyGroupCreated, kNotifyGroupDismissed, kNotifyJoinGroupRequest, kNotifyJoinGroupResult, kNotifyInviteToGroupRequest, kNotifyInviteToGroupResult, kNotifyAddGroupMembersResult, kNotifyQuitedGroup, kNotifyRemoveGroupMembersResult, kNotifyGroupPropertiesUpdated, kNotifyGroupPropertiesDeleted, kNotifyGroupMemberPropertiesUpdated, kNotifyGroupMemberPropertiesDeleted, kP2PNotify, kBatchNotify, kGroupNotify, kNotifyNewChatAdded, kNotifyChatAttrChanged, kNotifyChatDeleted, kNotifySignalMessage};
        }

        static {
            kUnKnown = new Action("kUnKnown", 0);
            kLogin = new Action("kLogin", 1);
            kLogout = new Action("kLogout", 2);
            kPingOverTime = new Action("kPingOverTime", 3);
            kPullMsg = new Action("kPullMsg", 4);
            kReversePullMsg = new Action("kReversePullMsg", 5);
            kMsgNotify = new Action("kMsgNotify", 6);
            kP2PChat = new Action("kP2PChat", 7);
            kGroupChat = new Action("kGroupChat", 8);
            kFanoutAppSessionChat = new Action("kFanoutAppSessionChat", 9);
            kRevokeAppSessionChat = new Action("kRevokeAppSessionChat", 10);
            kMultiCastAppSessionChat = new Action("kMultiCastAppSessionChat", 11);
            kModifyAppSessionChat = new Action("kModifyAppSessionChat", 12);
            kChatMessageModified = new Action("kChatMessageModified", 13);
            kBatchP2PChat = new Action("kBatchP2PChat", 14);
            kMultiCastP2PChat = new Action("kMultiCastP2PChat", 15);
            kBatchAppSessionChat = new Action("kBatchAppSessionChat", 16);
            kBroadCastAppSessionChat = new Action("kBroadCastAppSessionChat", 17);
            kBroadCastP2PChat = new Action("kBroadCastP2PChat", 18);
            kInsertChatHistory = new Action("kInsertChatHistory", 19);
            kAppSessionChat = new Action("kAppSessionChat", 20);
            kModifyP2PChat = new Action("kModifyP2PChat", 21);
            kRevokeP2PChat = new Action("kRevokeP2PChat", 22);
            kModifyGroupChat = new Action("kModifyGroupChat", 23);
            kRevokeGroupChat = new Action("kRevokeGroupChat", 24);
            kReadP2PChat = new Action("kReadP2PChat", 25);
            kModifyP2PChatAttr = new Action("kModifyP2PChatAttr", 26);
            kListBuddy = new Action("kListBuddy", 27);
            kAddBuddy = new Action("kAddBuddy", 28);
            kAcceptAddBuddy = new Action("kAcceptAddBuddy", 29);
            kRejectAddBuddy = new Action("kRejectAddBuddy", 30);
            kDelBuddy = new Action("kDelBuddy", 31);
            kNotifyAddBuddy = new Action("kNotifyAddBuddy", 32);
            kNotifyAcceptAddBuddy = new Action("kNotifyAcceptAddBuddy", 33);
            kNotifyRejectAddBuddy = new Action("kNotifyRejectAddBuddy", 34);
            kNotifyBuddyAdded = new Action("kNotifyBuddyAdded", 35);
            kNotifyBuddyDeleted = new Action("kNotifyBuddyDeleted", 36);
            kNotifyBlacklistAddedRequest = new Action("kNotifyBlacklistAddedRequest", 37);
            kNotifyBlacklistRemovedRequest = new Action("kNotifyBlacklistRemovedRequest", 38);
            kCreateGroup = new Action("kCreateGroup", 39);
            kDismissGroup = new Action("kDismissGroup", 40);
            kJoinGroup = new Action("kJoinGroup", 41);
            kProcessJoinGroup = new Action("kProcessJoinGroup", 42);
            kInviteToGroup = new Action("kInviteToGroup", 43);
            kProcessInviteToGroup = new Action("kProcessInviteToGroup", 44);
            kPullInGroup = new Action("kPullInGroup", 45);
            kQuitGroup = new Action("kQuitGroup", 46);
            kKickOutOfGroup = new Action("kKickOutOfGroup", 47);
            kSetGroupProperties = new Action("kSetGroupProperties", 48);
            kDelGroupProperties = new Action("kDelGroupProperties", 49);
            kSetGroupMemberProperties = new Action("kSetGroupMemberProperties", 50);
            kDelGroupMemberProperties = new Action("kDelGroupMemberProperties", 51);
            kQueryGroupList = new Action("kQueryGroupList", 52);
            kGetGroupList = new Action("kGetGroupList", 53);
            kQueryGroupMembers = new Action("kQueryGroupMembers", 54);
            kGetGroupMembers = new Action("kGetGroupMembers", 55);
            kNotifyGroupCreated = new Action("kNotifyGroupCreated", 56);
            kNotifyGroupDismissed = new Action("kNotifyGroupDismissed", 57);
            kNotifyJoinGroupRequest = new Action("kNotifyJoinGroupRequest", 58);
            kNotifyJoinGroupResult = new Action("kNotifyJoinGroupResult", 59);
            kNotifyInviteToGroupRequest = new Action("kNotifyInviteToGroupRequest", 60);
            kNotifyInviteToGroupResult = new Action("kNotifyInviteToGroupResult", 61);
            kNotifyAddGroupMembersResult = new Action("kNotifyAddGroupMembersResult", 62);
            kNotifyQuitedGroup = new Action("kNotifyQuitedGroup", 63);
            kNotifyRemoveGroupMembersResult = new Action("kNotifyRemoveGroupMembersResult", 64);
            kNotifyGroupPropertiesUpdated = new Action("kNotifyGroupPropertiesUpdated", 65);
            kNotifyGroupPropertiesDeleted = new Action("kNotifyGroupPropertiesDeleted", 66);
            kNotifyGroupMemberPropertiesUpdated = new Action("kNotifyGroupMemberPropertiesUpdated", 67);
            kNotifyGroupMemberPropertiesDeleted = new Action("kNotifyGroupMemberPropertiesDeleted", 68);
            kP2PNotify = new Action("kP2PNotify", 69);
            kBatchNotify = new Action("kBatchNotify", 70);
            kGroupNotify = new Action("kGroupNotify", 71);
            kNotifyNewChatAdded = new Action("kNotifyNewChatAdded", 72);
            kNotifyChatAttrChanged = new Action("kNotifyChatAttrChanged", 73);
            kNotifyChatDeleted = new Action("kNotifyChatDeleted", 74);
            kNotifySignalMessage = new Action("kNotifySignalMessage", 75);
            $VALUES = $values();
        }

        private Action(String r1, int r2) {
            super(r1, r2);
        }

        public static Action valueOf(String r1) {
            return (Action) Enum.valueOf(Action.class, r1);
        }

        public static Action[] values() {
            return (Action[]) $VALUES.clone();
        }
    }

    @Metadata
    public static final enum Attribute extends Enum<Attribute> {
        private static final /* synthetic */ Attribute[] $VALUES = null;
        public static final Attribute kAccept = null;
        public static final Attribute kCallback = null;
        public static final Attribute kReplace = null;
        private final int value;

        private static final /* synthetic */ Attribute[] $values() {
            return new Attribute[]{kAccept, kCallback, kReplace};
        }

        static {
            kAccept = new Attribute("kAccept", 0, 0);
            kCallback = new Attribute("kCallback", 1, 1);
            kReplace = new Attribute("kReplace", 2, 2);
            $VALUES = $values();
        }

        private Attribute(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static Attribute valueOf(String r1) {
            return (Attribute) Enum.valueOf(Attribute.class, r1);
        }

        public static Attribute[] values() {
            return (Attribute[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    @Metadata
    public static final enum RevokeOption extends Enum<RevokeOption> {
        private static final /* synthetic */ RevokeOption[] $VALUES = null;
        public static final RevokeOption kMarkMessage = null;
        public static final RevokeOption kRemoveMessage = null;

        private static final /* synthetic */ RevokeOption[] $values() {
            return new RevokeOption[]{kRemoveMessage, kMarkMessage};
        }

        static {
            kRemoveMessage = new RevokeOption("kRemoveMessage", 0);
            kMarkMessage = new RevokeOption("kMarkMessage", 1);
            $VALUES = $values();
        }

        private RevokeOption(String r1, int r2) {
            super(r1, r2);
        }

        public static RevokeOption valueOf(String r1) {
            return (RevokeOption) Enum.valueOf(RevokeOption.class, r1);
        }

        public static RevokeOption[] values() {
            return (RevokeOption[]) $VALUES.clone();
        }
    }

    @Metadata
    public static final enum RevokeType extends Enum<RevokeType> {
        private static final /* synthetic */ RevokeType[] $VALUES = null;
        public static final RevokeType kReportRevoke = null;
        public static final RevokeType kUserRevoke = null;
        private final int value;

        private static final /* synthetic */ RevokeType[] $values() {
            return new RevokeType[]{kUserRevoke, kReportRevoke};
        }

        static {
            kUserRevoke = new RevokeType("kUserRevoke", 0, 0);
            kReportRevoke = new RevokeType("kReportRevoke", 1, 1);
            $VALUES = $values();
        }

        private RevokeType(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static RevokeType valueOf(String r1) {
            return (RevokeType) Enum.valueOf(RevokeType.class, r1);
        }

        public static RevokeType[] values() {
            return (RevokeType[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    @Metadata
    @Serializable
    public static final class a {

        @NotNull
        public static final c Companion = null;
        private final long a;
        private final long b;

        @NotNull
        private final String c;
        private final long d;

        @NotNull
        private final String e;
        private final long f;
        private final int g;

        @NotNull
        private final byte[] h;

        @NotNull
        private final String i;

        /* JADX INFO: renamed from: kmm.com.hummer.im._internals.proto.ImProto$a$a, reason: collision with other inner class name */
        @Metadata
        @Deprecated
        public static final class C2769a implements kotlinx.serialization.internal.g0<a> {

            @NotNull
            public static final C2769a a = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

            static {
                C2769a r0 = new C2769a();
                a = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ImProto.ChatMessageModifiedRequest", r0, 9);
                r1.l("logId", true);
                r1.r(new ProtoNumber.Impl(1));
                r1.l("appId", true);
                r1.r(new ProtoNumber.Impl(2));
                r1.l("fromIdType", true);
                r1.r(new ProtoNumber.Impl(3));
                r1.l("fromId", true);
                r1.r(new ProtoNumber.Impl(4));
                r1.l("toIdType", true);
                r1.r(new ProtoNumber.Impl(5));
                r1.l("toId", true);
                r1.r(new ProtoNumber.Impl(6));
                r1.l("msgType", true);
                r1.r(new ProtoNumber.Impl(7));
                r1.l(RemoteMessageConst.Notification.CONTENT, true);
                r1.r(new ProtoNumber.Impl(8));
                r1.l("uuid", true);
                r1.r(new ProtoNumber.Impl(9));
                b = r1;
            }

            private C2769a() {
            }

            @NotNull
            public a a(@NotNull kotlinx.serialization.encoding.e r34) {
                Intrinsics.checkNotNullParameter(r34, "decoder");
                kotlinx.serialization.descriptors.f r1 = getDescriptor();
                kotlinx.serialization.encoding.c r0 = r34.b(r1);
                if (r0.m() == false) goto L5;
                long r12 = r0.g(r1, 0);
                long r14 = r0.g(r1, 1);
                String r2 = r0.k(r1, 2);
                long r16 = r0.g(r1, 3);
                String r6 = r0.k(r1, 4);
                long r8 = r0.g(r1, 5);
                int r4 = r0.h(r1, 6);
                Object r3 = r0.z(r1, 7, kotlinx.serialization.internal.k.c, null);
                String r19 = r2;
                int r25 = r4;
                String r27 = r0.k(r1, 8);
                String r22 = r6;
                long r23 = r8;
                long r20 = r16;
                long r17 = r14;
                int r15 = 511;
                long r18 = r12;
            L23:
                r0.c(r1);
                return new a(r15, r18, r17, r19, r20, r22, r23, r25, (byte[]) r3, r27, null);
            L5:
                long r13 = 0;
                Object r110 = null;
                String r111 = null;
                String r112 = null;
                String r113 = null;
                long r114 = 0;
                long r21 = 0;
                long r24 = 0;
                int r5 = 0;
                int r10 = 0;
                boolean r26 = true;
            L6:
                if (r26 == false) goto L22;
                int r115 = r0.S(r1);
                switch(r115) {
                    case -1: goto L21;
                    case 0: goto L20;
                    case 1: goto L18;
                    case 2: goto L17;
                    case 3: goto L16;
                    case 4: goto L15;
                    case 5: goto L14;
                    case 6: goto L13;
                    case 7: goto L12;
                    case 8: goto L11;
                    default: goto L10;
                };
            L10:
                throw new UnknownFieldException(r115);
            L20:
                r114 = r0.g(r1, 0);
                r10 = r10 | 1;
                goto L6
            L21:
                r26 = false;
                goto L6
            L11:
                r111 = r0.k(r1, 8);
                r10 = r10 | 256;
                goto L6
            L12:
                r110 = r0.z(r1, 7, kotlinx.serialization.internal.k.c, r110);
                r10 = r10 | TJ.FLAG_FORCESSE3;
                goto L6
            L13:
                r5 = r0.h(r1, 6);
                r10 = r10 | 64;
                goto L6
            L14:
                r13 = r0.g(r1, 5);
                r10 = r10 | 32;
                goto L6
            L15:
                r113 = r0.k(r1, 4);
                r10 = r10 | 16;
                goto L6
            L16:
                r24 = r0.g(r1, 3);
                r10 = r10 | 8;
                goto L6
            L17:
                r112 = r0.k(r1, 2);
                r10 = r10 | 4;
                goto L6
            L18:
                r21 = r0.g(r1, 1);
                r10 = r10 | 2;
                goto L6
            L22:
                r25 = r5;
                r3 = r110;
                r27 = r111;
                r18 = r114;
                r19 = r112;
                r15 = r10;
                r22 = r113;
                r17 = r21;
                r20 = r24;
                r23 = r13;
                goto L23
            }

            public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull a r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                a.h(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
                z1 r2 = z1.a;
                return new kotlinx.serialization.c[]{r1, r1, r2, r1, r2, r1, kotlinx.serialization.internal.p0.a, kotlinx.serialization.internal.k.c, r2};
            }

            @Override // kotlinx.serialization.b
            public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
                return a(r1);
            }

            @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return b;
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                b(r1, (a) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return kotlinx.serialization.internal.g0.a.a(this);
            }
        }

        @Metadata
        public static final class b {
            private long a;
            private long b;

            @NotNull
            private String c;
            private long d;

            @NotNull
            private String e;
            private long f;
            private int g;

            @NotNull
            private byte[] h;

            @NotNull
            private String i;

            @Nullable
            private a j;

            public b() {
                this.c = "";
                this.e = "";
                this.h = new byte[0];
                this.i = "";
            }

            @NotNull
            public final a a() {
                a r0 = this.j;
                if (r0 == null) goto L5;
                return r0;
            L5:
                return new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
            }

            @NotNull
            public final b b(@NotNull byte[] r4) {
                Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
                kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
                this.j = (a) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(a.class)), r4);
                return this;
            }
        }

        @Metadata
        public static final class c {
            private c() {
            }

            public /* synthetic */ c(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final b a() {
                return new b();
            }

            @NotNull
            public final kotlinx.serialization.c<a> serializer() {
                return C2769a.a;
            }
        }

        static {
            Companion = new c(null);
        }

        public a() {
            this(0, 0, null, 0, null, 0, 0, null, null, 511, null);
        }

        @Deprecated
        public /* synthetic */ a(int r10, @ProtoNumber(number = 1) long r11, @ProtoNumber(number = 2) long r13, @ProtoNumber(number = 3) String r15, @ProtoNumber(number = 4) long r16, @ProtoNumber(number = 5) String r18, @ProtoNumber(number = 6) long r19, @ProtoNumber(number = 7) int r21, @ProtoNumber(number = 8) byte[] r22, @ProtoNumber(number = 9) String r23, u1 r24) {
            if ((r10 & 0) == 0) goto L5;
            kotlinx.serialization.internal.k1.a(r10, 0, C2769a.a.getDescriptor());
        L5:
            long r4 = 0;
            if ((r10 & 1) != 0) goto L8;
            this.a = 0;
        L10:
            if ((r10 & 2) != 0) goto L12;
            this.b = 0;
        L14:
            if ((r10 & 4) != 0) goto L16;
            this.c = "";
        L18:
            if ((r10 & 8) != 0) goto L20;
            this.d = 0;
        L22:
            if ((r10 & 16) != 0) goto L24;
            this.e = "";
        L26:
            if ((r10 & 32) == 0) goto L29;
            r4 = r19;
        L29:
            this.f = r4;
            if ((r10 & 64) != 0) goto L32;
            this.g = 0;
        L34:
            if ((r10 & TJ.FLAG_FORCESSE3) != 0) goto L36;
            this.h = new byte[0];
        L38:
            if ((r10 & 256) != 0) goto L40;
            this.i = "";
            return;
        L40:
            this.i = r23;
            return;
        L36:
            this.h = r22;
            goto L38
        L32:
            this.g = r21;
            goto L34
        L24:
            this.e = r18;
            goto L26
        L20:
            this.d = r16;
            goto L22
        L16:
            this.c = r15;
            goto L18
        L12:
            this.b = r13;
            goto L14
        L8:
            this.a = r11;
            goto L10
        }

        public a(long r2, long r4, @NotNull String r6, long r7, @NotNull String r9, long r10, int r12, @NotNull byte[] r13, @NotNull String r14) {
            Intrinsics.checkNotNullParameter(r6, "fromIdType");
            Intrinsics.checkNotNullParameter(r9, "toIdType");
            Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.Notification.CONTENT);
            Intrinsics.checkNotNullParameter(r14, "uuid");
            this.a = r2;
            this.b = r4;
            this.c = r6;
            this.d = r7;
            this.e = r9;
            this.f = r10;
            this.g = r12;
            this.h = r13;
            this.i = r14;
        }

        public /* synthetic */ a(long r16, long r18, String r20, long r21, String r23, long r24, int r26, byte[] r27, String r28, int r29, DefaultConstructorMarker r30) {
            long r2 = 0;
            if ((r29 & 1) == 0) goto L5;
            long r4 = 0;
        L7:
            if ((r29 & 2) == 0) goto L9;
            long r6 = 0;
        L10:
            String r8 = "";
            if ((r29 & 4) == 0) goto L13;
            String r1 = "";
        L15:
            if ((r29 & 8) == 0) goto L17;
            long r9 = 0;
        L19:
            if ((r29 & 16) == 0) goto L21;
            String r11 = "";
        L23:
            if ((r29 & 32) != 0) goto L27;
            r2 = r24;
        L27:
            if ((r29 & 64) == 0) goto L29;
            int r12 = 0;
        L31:
            if ((r29 & TJ.FLAG_FORCESSE3) == 0) goto L33;
            byte[] r13 = new byte[0];
        L35:
            if ((r29 & 256) != 0) goto L38;
            r8 = r28;
        L38:
            this(r4, r6, r1, r9, r11, r2, r12, r13, r8);
            return;
        L33:
            r13 = r27;
            goto L35
        L29:
            r12 = r26;
            goto L31
        L21:
            r11 = r23;
            goto L23
        L17:
            r9 = r21;
            goto L19
        L13:
            r1 = r20;
            goto L15
        L9:
            r6 = r18;
            goto L10
        L5:
            r4 = r16;
            goto L7
        }

        @JvmStatic
        public static final void h(@NotNull a r9, @NotNull kotlinx.serialization.encoding.d r10, @NotNull kotlinx.serialization.descriptors.f r11) {
            Intrinsics.checkNotNullParameter(r9, "self");
            Intrinsics.checkNotNullParameter(r10, "output");
            Intrinsics.checkNotNullParameter(r11, "serialDesc");
            boolean r0 = false;
            if (r10.E(r11, 0) == false) goto L6;
        L4:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            r10.I(r11, 0, r9.a);
        L12:
            if (r10.E(r11, 1) == false) goto L15;
        L13:
            boolean r2 = true;
        L18:
            if (r2 == false) goto L21;
            r10.I(r11, 1, r9.b);
        L21:
            if (r10.E(r11, 2) == false) goto L24;
        L22:
            boolean r5 = true;
        L27:
            if (r5 == false) goto L30;
            r10.C(r11, 2, r9.c);
        L30:
            if (r10.E(r11, 3) == false) goto L33;
        L31:
            boolean r6 = true;
        L36:
            if (r6 == false) goto L39;
            r10.I(r11, 3, r9.d);
        L39:
            if (r10.E(r11, 4) == false) goto L42;
        L40:
            boolean r7 = true;
        L45:
            if (r7 == false) goto L48;
            r10.C(r11, 4, r9.e);
        L48:
            if (r10.E(r11, 5) == false) goto L51;
        L49:
            boolean r3 = true;
        L54:
            if (r3 == false) goto L57;
            r10.I(r11, 5, r9.f);
        L57:
            if (r10.E(r11, 6) == false) goto L60;
        L58:
            boolean r4 = true;
        L63:
            if (r4 == false) goto L66;
            r10.y(r11, 6, r9.g);
        L66:
            if (r10.E(r11, 7) == false) goto L69;
        L67:
            boolean r8 = true;
        L72:
            if (r8 == false) goto L75;
            r10.h0(r11, 7, kotlinx.serialization.internal.k.c, r9.h);
        L75:
            if (r10.E(r11, 8) == false) goto L78;
        L76:
            r0 = true;
        L80:
            if (r0 == false) goto L83;
            r10.C(r11, 8, r9.i);
            return;
        L83:
            return;
        L78:
            if (Intrinsics.c(r9.i, "") == true) goto L80;
        L69:
            if (Intrinsics.c(r9.h, new byte[0]) == false) goto L67;
            r8 = false;
            goto L72
        L60:
            if (r9.g != 0) goto L58;
            r4 = false;
            goto L63
        L51:
            if (r9.f != 0) goto L49;
            r3 = false;
            goto L54
        L42:
            if (Intrinsics.c(r9.e, "") == false) goto L40;
            r7 = false;
            goto L45
        L33:
            if (r9.d != 0) goto L31;
            r6 = false;
            goto L36
        L24:
            if (Intrinsics.c(r9.c, "") == false) goto L22;
            r5 = false;
            goto L27
        L15:
            if (r9.b != 0) goto L13;
            r2 = false;
            goto L18
        L6:
            if (r9.a != 0) goto L4;
            r1 = false;
            goto L9
        }

        @NotNull
        public final byte[] a() {
            return this.h;
        }

        public final long b() {
            return this.d;
        }

        @NotNull
        public final String c() {
            return this.c;
        }

        public final int d() {
            return this.g;
        }

        public final long e() {
            return this.f;
        }

        @NotNull
        public final String f() {
            return this.e;
        }

        @NotNull
        public final String g() {
            return this.i;
        }
    }

    @Metadata
    @Serializable
    public static final class b {

        @NotNull
        public static final c Companion = null;

        @NotNull
        private final String a;
        private final long b;

        @NotNull
        private final String c;

        @Metadata
        @Deprecated
        public static final class a implements kotlinx.serialization.internal.g0<b> {

            @NotNull
            public static final a a = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

            static {
                a r0 = new a();
                a = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ImProto.ID", r0, 3);
                r1.l("idType", true);
                r1.r(new ProtoNumber.Impl(1));
                r1.l("id", true);
                r1.r(new ProtoNumber.Impl(2));
                r1.l("region", true);
                r1.r(new ProtoNumber.Impl(3));
                b = r1;
            }

            private a() {
            }

            @NotNull
            public b a(@NotNull kotlinx.serialization.encoding.e r19) {
                Intrinsics.checkNotNullParameter(r19, "decoder");
                kotlinx.serialization.descriptors.f r1 = getDescriptor();
                kotlinx.serialization.encoding.c r0 = r19.b(r1);
                if (r0.m() == false) goto L5;
                String r2 = r0.k(r1, 0);
                long r4 = r0.g(r1, 1);
                String r13 = r2;
                String r16 = r0.k(r1, 2);
                long r14 = r4;
                int r12 = 7;
            L19:
                r0.c(r1);
                return new b(r12, r13, r14, r16, null);
            L5:
                String r3 = null;
                long r7 = 0;
                int r9 = 0;
                boolean r10 = true;
                String r6 = null;
            L6:
                if (r10 == false) goto L18;
                int r11 = r0.S(r1);
                if (r11 != (-1)) goto L9;
                r10 = false;
                goto L6
            L9:
                if (r11 != 0) goto L10;
                r3 = r0.k(r1, 0);
                r9 = r9 | 1;
                goto L6
            L10:
                if (r11 != 1) goto L11;
                r7 = r0.g(r1, 1);
                r9 = r9 | 2;
                goto L6
            L11:
                if (r11 != 2) goto L14;
                r6 = r0.k(r1, 2);
                r9 = r9 | 4;
                goto L6
            L14:
                throw new UnknownFieldException(r11);
            L18:
                r13 = r3;
                r16 = r6;
                r14 = r7;
                r12 = r9;
                goto L19
            }

            public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull b r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                b.c(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                z1 r1 = z1.a;
                return new kotlinx.serialization.c[]{r1, kotlinx.serialization.internal.z0.a, r1};
            }

            @Override // kotlinx.serialization.b
            public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
                return a(r1);
            }

            @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return b;
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                b(r1, (b) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return kotlinx.serialization.internal.g0.a.a(this);
            }
        }

        /* JADX INFO: renamed from: kmm.com.hummer.im._internals.proto.ImProto$b$b, reason: collision with other inner class name */
        @Metadata
        public static final class C2770b {

            @NotNull
            private String a;
            private long b;

            @NotNull
            private String c;

            @Nullable
            private b d;

            public C2770b() {
                this.a = "";
                this.c = "";
            }

            @NotNull
            public final b a() {
                b r0 = this.d;
                if (r0 == null) goto L5;
                return r0;
            L5:
                return new b(this.a, this.b, this.c);
            }

            @NotNull
            public final C2770b b(long r1) {
                this.b = r1;
                return this;
            }

            @NotNull
            public final C2770b c(@NotNull String r2) {
                Intrinsics.checkNotNullParameter(r2, "idType");
                this.a = r2;
                return this;
            }
        }

        @Metadata
        public static final class c {
            private c() {
            }

            public /* synthetic */ c(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final C2770b a() {
                return new C2770b();
            }

            @NotNull
            public final kotlinx.serialization.c<b> serializer() {
                return a.a;
            }
        }

        static {
            Companion = new c(null);
        }

        public b() {
            this(null, 0, null, 7, null);
        }

        @Deprecated
        public /* synthetic */ b(int r2, @ProtoNumber(number = 1) String r3, @ProtoNumber(number = 2) long r4, @ProtoNumber(number = 3) String r6, u1 r7) {
            if ((r2 & 0) == 0) goto L6;
            kotlinx.serialization.internal.k1.a(r2, 0, a.a.getDescriptor());
        L6:
            if ((r2 & 1) != 0) goto L8;
            this.a = "";
        L10:
            if ((r2 & 2) != 0) goto L12;
            this.b = 0;
        L14:
            if ((r2 & 4) != 0) goto L16;
            this.c = "";
            return;
        L16:
            this.c = r6;
            return;
        L12:
            this.b = r4;
            goto L14
        L8:
            this.a = r3;
            goto L10
        }

        public b(@NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "idType");
            Intrinsics.checkNotNullParameter(r5, "region");
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        public /* synthetic */ b(String r2, long r3, String r5, int r6, DefaultConstructorMarker r7) {
            if ((r6 & 1) == 0) goto L6;
            r2 = "";
        L6:
            if ((r6 & 2) == 0) goto L9;
            r3 = 0;
        L9:
            if ((r6 & 4) == 0) goto L11;
            r5 = "";
        L11:
            this(r2, r3, r5);
        }

        @JvmStatic
        public static final void c(@NotNull b r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
            Intrinsics.checkNotNullParameter(r8, "self");
            Intrinsics.checkNotNullParameter(r9, "output");
            Intrinsics.checkNotNullParameter(r10, "serialDesc");
            boolean r0 = false;
            if (r9.E(r10, 0) == false) goto L6;
        L4:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            r9.C(r10, 0, r8.a);
        L12:
            if (r9.E(r10, 1) == false) goto L15;
        L13:
            boolean r2 = true;
        L18:
            if (r2 == false) goto L21;
            r9.I(r10, 1, r8.b);
        L21:
            if (r9.E(r10, 2) == false) goto L24;
        L22:
            r0 = true;
        L26:
            if (r0 == false) goto L29;
            r9.C(r10, 2, r8.c);
            return;
        L29:
            return;
        L24:
            if (Intrinsics.c(r8.c, "") == true) goto L26;
        L15:
            if (r8.b != 0) goto L13;
            r2 = false;
            goto L18
        L6:
            if (Intrinsics.c(r8.a, "") == false) goto L4;
            r1 = false;
            goto L9
        }

        public final long a() {
            return this.b;
        }

        @NotNull
        public final String b() {
            return this.a;
        }
    }

    @Metadata
    @Serializable
    public static final class c {

        @NotNull
        public static final b Companion = null;
        private final long a;
        private final int b;

        @NotNull
        private final byte[] c;
        private final long d;

        @NotNull
        private final String e;

        @NotNull
        private final String f;
        private final long g;
        private final int h;
        private final boolean i;
        private final int j;
        private final boolean k;
        private final int l;

        @Metadata
        @Deprecated
        public static final class a implements kotlinx.serialization.internal.g0<c> {

            @NotNull
            public static final a a = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

            static {
                a r0 = new a();
                a = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ImProto.Msg", r0, 12);
                r1.l("seqId", true);
                r1.r(new ProtoNumber.Impl(1));
                r1.l("action", true);
                r1.r(new ProtoNumber.Impl(2));
                r1.l(RemoteMessageConst.Notification.CONTENT, true);
                r1.r(new ProtoNumber.Impl(3));
                r1.l("timestamp", true);
                r1.r(new ProtoNumber.Impl(4));
                r1.l("uri", true);
                r1.r(new ProtoNumber.Impl(5));
                r1.l("uuid", true);
                r1.r(new ProtoNumber.Impl(6));
                r1.l("term", true);
                r1.r(new ProtoNumber.Impl(7));
                r1.l("integrityChecSeq", true);
                r1.r(new ProtoNumber.Impl(8));
                r1.l("markRevoked", true);
                r1.r(new ProtoNumber.Impl(9));
                r1.l("revokeType", true);
                r1.r(new ProtoNumber.Impl(10));
                r1.l("markRead", true);
                r1.r(new ProtoNumber.Impl(11));
                r1.l("attribute", true);
                r1.r(new ProtoNumber.Impl(12));
                b = r1;
            }

            private a() {
            }

            @NotNull
            public c a(@NotNull kotlinx.serialization.encoding.e r35) {
                Intrinsics.checkNotNullParameter(r35, "decoder");
                kotlinx.serialization.descriptors.f r1 = getDescriptor();
                kotlinx.serialization.encoding.c r0 = r35.b(r1);
                int r3 = 11;
                int r15 = 0;
                if (r0.m() == false) goto L5;
                long r16 = r0.g(r1, 0);
                int r2 = r0.h(r1, 1);
                Object r12 = r0.z(r1, 2, kotlinx.serialization.internal.k.c, null);
                long r13 = r0.g(r1, 3);
                String r9 = r0.k(r1, 4);
                String r8 = r0.k(r1, 5);
                long r17 = r0.g(r1, 6);
                int r6 = r0.h(r1, 7);
                boolean r7 = r0.d0(r1, 8);
                int r5 = r0.h(r1, 9);
                boolean r4 = r0.d0(r1, 10);
                int r29 = r0.h(r1, 11);
                boolean r28 = r4;
                int r27 = r5;
                int r25 = r6;
                boolean r26 = r7;
                String r22 = r8;
                String r21 = r9;
                long r19 = r13;
                long r23 = r17;
                int r14 = 4095;
                int r18 = r2;
            L27:
                r0.c(r1);
                return new c(r14, r16, r18, (byte[]) r12, r19, r21, r22, r23, r25, r26, r27, r28, r29, null);
            L5:
                Object r110 = null;
                String r24 = null;
                String r210 = null;
                long r211 = 0;
                long r212 = 0;
                long r213 = 0;
                int r10 = 0;
                int r111 = 0;
                boolean r112 = false;
                int r113 = 0;
                int r114 = 0;
                boolean r115 = false;
                boolean r214 = true;
            L6:
                if (r214 == false) goto L26;
                int r116 = r0.S(r1);
                switch(r116) {
                    case -1: goto L25;
                    case 0: goto L22;
                    case 1: goto L21;
                    case 2: goto L20;
                    case 3: goto L19;
                    case 4: goto L18;
                    case 5: goto L17;
                    case 6: goto L16;
                    case 7: goto L15;
                    case 8: goto L14;
                    case 9: goto L13;
                    case 10: goto L12;
                    case 11: goto L11;
                    default: goto L10;
                };
            L10:
                throw new UnknownFieldException(r116);
            L25:
                r3 = 11;
                r214 = false;
                goto L6
            L11:
                r111 = r0.h(r1, r3);
                r15 = r15 | 2048;
                goto L6
            L12:
                r112 = r0.d0(r1, 10);
                r15 = r15 | Segment.SHARE_MINIMUM;
                goto L6
            L13:
                r113 = r0.h(r1, 9);
                r15 = r15 | 512;
                goto L6
            L14:
                r115 = r0.d0(r1, 8);
                r15 = r15 | 256;
                goto L6
            L15:
                r114 = r0.h(r1, 7);
                r15 = r15 | TJ.FLAG_FORCESSE3;
                goto L6
            L16:
                r213 = r0.g(r1, 6);
                r15 = r15 | 64;
                goto L6
            L17:
                r210 = r0.k(r1, 5);
                r15 = r15 | 32;
                goto L6
            L18:
                r24 = r0.k(r1, 4);
                r15 = r15 | 16;
                goto L6
            L19:
                r211 = r0.g(r1, 3);
                r15 = r15 | 8;
                goto L6
            L20:
                r110 = r0.z(r1, 2, kotlinx.serialization.internal.k.c, r110);
                r15 = r15 | 4;
            L23:
                r3 = 11;
                goto L6
            L21:
                r10 = r0.h(r1, 1);
                r15 = r15 | 2;
                goto L23
            L22:
                r212 = r0.g(r1, 0);
                r15 = r15 | 1;
                goto L23
            L26:
                r29 = r111;
                r12 = r110;
                r14 = r15;
                int r31 = r113;
                r18 = r10;
                long r32 = r213;
                r28 = r112;
                r27 = r31;
                r16 = r212;
                r25 = r114;
                r26 = r115;
                r19 = r211;
                r21 = r24;
                r22 = r210;
                r23 = r32;
                goto L27
            }

            public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull c r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                c.k(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
                kotlinx.serialization.internal.p0 r2 = kotlinx.serialization.internal.p0.a;
                z1 r3 = z1.a;
                kotlinx.serialization.internal.i r4 = kotlinx.serialization.internal.i.a;
                return new kotlinx.serialization.c[]{r1, r2, kotlinx.serialization.internal.k.c, r1, r3, r3, r1, r2, r4, r2, r4, r2};
            }

            @Override // kotlinx.serialization.b
            public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
                return a(r1);
            }

            @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return b;
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                b(r1, (c) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return kotlinx.serialization.internal.g0.a.a(this);
            }
        }

        @Metadata
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final kotlinx.serialization.c<c> serializer() {
                return a.a;
            }
        }

        static {
            Companion = new b(null);
        }

        public c() {
            this(0, 0, null, 0, null, null, 0, 0, false, 0, false, 0, 4095, null);
        }

        @Deprecated
        public /* synthetic */ c(int r9, @ProtoNumber(number = 1) long r10, @ProtoNumber(number = 2) int r12, @ProtoNumber(number = 3) byte[] r13, @ProtoNumber(number = 4) long r14, @ProtoNumber(number = 5) String r16, @ProtoNumber(number = 6) String r17, @ProtoNumber(number = 7) long r18, @ProtoNumber(number = 8) int r20, @ProtoNumber(number = 9) boolean r21, @ProtoNumber(number = 10) int r22, @ProtoNumber(number = 11) boolean r23, @ProtoNumber(number = 12) int r24, u1 r25) {
            if ((r9 & 0) == 0) goto L5;
            kotlinx.serialization.internal.k1.a(r9, 0, a.a.getDescriptor());
        L5:
            long r4 = 0;
            if ((r9 & 1) != 0) goto L8;
            this.a = 0;
        L10:
            if ((r9 & 2) != 0) goto L12;
            this.b = 0;
        L14:
            if ((r9 & 4) != 0) goto L16;
            this.c = new byte[0];
        L18:
            if ((r9 & 8) != 0) goto L20;
            this.d = 0;
        L22:
            if ((r9 & 16) != 0) goto L24;
            this.e = "";
        L26:
            if ((r9 & 32) != 0) goto L28;
            this.f = "";
        L30:
            if ((r9 & 64) == 0) goto L33;
            r4 = r18;
        L33:
            this.g = r4;
            if ((r9 & TJ.FLAG_FORCESSE3) != 0) goto L36;
            this.h = 0;
        L38:
            if ((r9 & 256) != 0) goto L40;
            this.i = false;
        L42:
            if ((r9 & 512) != 0) goto L44;
            this.j = 0;
        L46:
            if ((r9 & Segment.SHARE_MINIMUM) != 0) goto L48;
            this.k = false;
        L50:
            if ((r9 & 2048) != 0) goto L52;
            this.l = 0;
            return;
        L52:
            this.l = r24;
            return;
        L48:
            this.k = r23;
            goto L50
        L44:
            this.j = r22;
            goto L46
        L40:
            this.i = r21;
            goto L42
        L36:
            this.h = r20;
            goto L38
        L28:
            this.f = r17;
            goto L30
        L24:
            this.e = r16;
            goto L26
        L20:
            this.d = r14;
            goto L22
        L16:
            this.c = r13;
            goto L18
        L12:
            this.b = r12;
            goto L14
        L8:
            this.a = r10;
            goto L10
        }

        public c(long r7, int r9, @NotNull byte[] r10, long r11, @NotNull String r13, @NotNull String r14, long r15, int r17, boolean r18, int r19, boolean r20, int r21) {
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.CONTENT);
            Intrinsics.checkNotNullParameter(r13, "uri");
            Intrinsics.checkNotNullParameter(r14, "uuid");
            this.a = r7;
            this.b = r9;
            this.c = r10;
            this.d = r11;
            this.e = r13;
            this.f = r14;
            this.g = r15;
            this.h = r17;
            this.i = r18;
            this.j = r19;
            this.k = r20;
            this.l = r21;
        }

        public /* synthetic */ c(long r17, int r19, byte[] r20, long r21, String r23, String r24, long r25, int r27, boolean r28, int r29, boolean r30, int r31, int r32, DefaultConstructorMarker r33) {
            long r2 = 0;
            if ((r32 & 1) == 0) goto L5;
            long r4 = 0;
        L6:
            int r6 = 0;
            if ((r32 & 2) == 0) goto L9;
            int r1 = 0;
        L11:
            if ((r32 & 4) == 0) goto L13;
            byte[] r7 = new byte[0];
        L15:
            if ((r32 & 8) == 0) goto L17;
            long r8 = 0;
        L18:
            String r11 = "";
            if ((r32 & 16) == 0) goto L21;
            String r10 = "";
        L23:
            if ((r32 & 32) != 0) goto L27;
            r11 = r24;
        L27:
            if ((r32 & 64) != 0) goto L31;
            r2 = r25;
        L31:
            if ((r32 & TJ.FLAG_FORCESSE3) == 0) goto L33;
            int r12 = 0;
        L35:
            if ((r32 & 256) == 0) goto L37;
            boolean r13 = false;
        L39:
            if ((r32 & 512) == 0) goto L41;
            int r14 = 0;
        L43:
            if ((r32 & Segment.SHARE_MINIMUM) == 0) goto L45;
            boolean r15 = false;
        L47:
            if ((r32 & 2048) != 0) goto L50;
            r6 = r31;
        L50:
            this(r4, r1, r7, r8, r10, r11, r2, r12, r13, r14, r15, r6);
            return;
        L45:
            r15 = r30;
            goto L47
        L41:
            r14 = r29;
            goto L43
        L37:
            r13 = r28;
            goto L39
        L33:
            r12 = r27;
            goto L35
        L21:
            r10 = r23;
            goto L23
        L17:
            r8 = r21;
            goto L18
        L13:
            r7 = r20;
            goto L15
        L9:
            r1 = r19;
            goto L11
        L5:
            r4 = r17;
            goto L6
        }

        @JvmStatic
        public static final void k(@NotNull c r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
            Intrinsics.checkNotNullParameter(r8, "self");
            Intrinsics.checkNotNullParameter(r9, "output");
            Intrinsics.checkNotNullParameter(r10, "serialDesc");
            boolean r0 = false;
            if (r9.E(r10, 0) == false) goto L6;
        L4:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            r9.I(r10, 0, r8.a);
        L12:
            if (r9.E(r10, 1) == false) goto L15;
        L13:
            boolean r2 = true;
        L18:
            if (r2 == false) goto L21;
            r9.y(r10, 1, r8.b);
        L21:
            if (r9.E(r10, 2) == false) goto L24;
        L22:
            boolean r5 = true;
        L27:
            if (r5 == false) goto L30;
            r9.h0(r10, 2, kotlinx.serialization.internal.k.c, r8.c);
        L30:
            if (r9.E(r10, 3) == false) goto L33;
        L31:
            boolean r6 = true;
        L36:
            if (r6 == false) goto L39;
            r9.I(r10, 3, r8.d);
        L39:
            if (r9.E(r10, 4) == false) goto L42;
        L40:
            boolean r7 = true;
        L45:
            if (r7 == false) goto L48;
            r9.C(r10, 4, r8.e);
        L48:
            if (r9.E(r10, 5) == false) goto L51;
        L49:
            boolean r11 = true;
        L54:
            if (r11 == false) goto L57;
            r9.C(r10, 5, r8.f);
        L57:
            if (r9.E(r10, 6) == false) goto L60;
        L58:
            boolean r3 = true;
        L63:
            if (r3 == false) goto L66;
            r9.I(r10, 6, r8.g);
        L66:
            if (r9.E(r10, 7) == false) goto L69;
        L67:
            boolean r4 = true;
        L72:
            if (r4 == false) goto L75;
            r9.y(r10, 7, r8.h);
        L75:
            if (r9.E(r10, 8) == false) goto L78;
        L76:
            boolean r12 = true;
        L81:
            if (r12 == false) goto L84;
            r9.B(r10, 8, r8.i);
        L84:
            if (r9.E(r10, 9) == false) goto L87;
        L85:
            boolean r13 = true;
        L90:
            if (r13 == false) goto L93;
            r9.y(r10, 9, r8.j);
        L93:
            if (r9.E(r10, 10) == false) goto L96;
        L94:
            boolean r14 = true;
        L99:
            if (r14 == false) goto L102;
            r9.B(r10, 10, r8.k);
        L102:
            if (r9.E(r10, 11) == false) goto L105;
        L103:
            r0 = true;
        L107:
            if (r0 == false) goto L110;
            r9.y(r10, 11, r8.l);
            return;
        L110:
            return;
        L105:
            if (r8.l == 0) goto L107;
        L96:
            if (r8.k == true) goto L94;
            r14 = false;
            goto L99
        L87:
            if (r8.j != 0) goto L85;
            r13 = false;
            goto L90
        L78:
            if (r8.i == true) goto L76;
            r12 = false;
            goto L81
        L69:
            if (r8.h != 0) goto L67;
            r4 = false;
            goto L72
        L60:
            if (r8.g != 0) goto L58;
            r3 = false;
            goto L63
        L51:
            if (Intrinsics.c(r8.f, "") == false) goto L49;
            r11 = false;
            goto L54
        L42:
            if (Intrinsics.c(r8.e, "") == false) goto L40;
            r7 = false;
            goto L45
        L33:
            if (r8.d != 0) goto L31;
            r6 = false;
            goto L36
        L24:
            if (Intrinsics.c(r8.c, new byte[0]) == false) goto L22;
            r5 = false;
            goto L27
        L15:
            if (r8.b != 0) goto L13;
            r2 = false;
            goto L18
        L6:
            if (r8.a != 0) goto L4;
            r1 = false;
            goto L9
        }

        public final int a() {
            return this.b;
        }

        public final int b() {
            return this.l;
        }

        @NotNull
        public final byte[] c() {
            return this.c;
        }

        public final int d() {
            return this.h;
        }

        public final boolean e() {
            return this.k;
        }

        public final boolean f() {
            return this.i;
        }

        public final int g() {
            return this.j;
        }

        public final long h() {
            return this.a;
        }

        public final long i() {
            return this.g;
        }

        public final long j() {
            return this.d;
        }
    }

    @Metadata
    @Serializable
    public static final class d {

        @NotNull
        public static final c Companion = null;

        @NotNull
        private final String a;

        @NotNull
        private final String b;

        @NotNull
        private final byte[] c;

        @NotNull
        private final String d;
        private final boolean e;
        private final long f;

        @NotNull
        private final List<String> g;

        @Metadata
        @Deprecated
        public static final class a implements kotlinx.serialization.internal.g0<d> {

            @NotNull
            public static final a a = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

            static {
                a r0 = new a();
                a = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ImProto.OsPushMsg", r0, 7);
                r1.l("title", true);
                r1.r(new ProtoNumber.Impl(1));
                r1.l(RemoteMessageConst.Notification.CONTENT, true);
                r1.r(new ProtoNumber.Impl(2));
                r1.l("payload", true);
                r1.r(new ProtoNumber.Impl(3));
                r1.l(RemoteMessageConst.Notification.ICON, true);
                r1.r(new ProtoNumber.Impl(4));
                r1.l("disableOsPush", true);
                r1.r(new ProtoNumber.Impl(5));
                r1.l("pushId", true);
                r1.r(new ProtoNumber.Impl(6));
                r1.l("statsTags", true);
                r1.r(new ProtoNumber.Impl(7));
                b = r1;
            }

            private a() {
            }

            @NotNull
            public d a(@NotNull kotlinx.serialization.encoding.e r23) {
                Intrinsics.checkNotNullParameter(r23, "decoder");
                kotlinx.serialization.descriptors.f r1 = getDescriptor();
                kotlinx.serialization.encoding.c r0 = r23.b(r1);
                int r8 = 1;
                if (r0.m() == false) goto L5;
                String r2 = r0.k(r1, 0);
                String r9 = r0.k(r1, 1);
                Object r7 = r0.z(r1, 2, kotlinx.serialization.internal.k.c, null);
                String r5 = r0.k(r1, 3);
                boolean r6 = r0.d0(r1, 4);
                long r10 = r0.g(r1, 5);
                Object r3 = r0.z(r1, 6, new kotlinx.serialization.internal.f(z1.a), null);
                String r13 = r2;
                String r16 = r5;
                boolean r17 = r6;
                String r14 = r9;
                long r18 = r10;
                int r12 = 127;
            L22:
                r0.c(r1);
                return new d(r12, r13, r14, (byte[]) r7, r16, r17, r18, (List) r3, null);
            L5:
                Object r15 = null;
                String r19 = null;
                Object r110 = null;
                long r111 = 0;
                int r4 = 0;
                boolean r112 = true;
                String r11 = null;
                String r113 = null;
                boolean r20 = false;
            L6:
                if (r112 == false) goto L21;
                int r114 = r0.S(r1);
                switch(r114) {
                    case -1: goto L20;
                    case 0: goto L19;
                    case 1: goto L17;
                    case 2: goto L15;
                    case 3: goto L14;
                    case 4: goto L13;
                    case 5: goto L12;
                    case 6: goto L11;
                    default: goto L10;
                };
            L10:
                throw new UnknownFieldException(r114);
            L19:
                r11 = r0.k(r1, 0);
                r4 = r4 | 1;
                goto L6
            L20:
                r112 = false;
                goto L6
            L11:
                r110 = r0.z(r1, 6, new kotlinx.serialization.internal.f(z1.a), r110);
                r4 = r4 | 64;
            L16:
                r8 = 1;
                goto L6
            L12:
                r111 = r0.g(r1, 5);
                r4 = r4 | 32;
                goto L16
            L13:
                r20 = r0.d0(r1, 4);
                r4 = r4 | 16;
                goto L16
            L14:
                r19 = r0.k(r1, 3);
                r4 = r4 | 8;
                goto L16
            L15:
                r15 = r0.z(r1, 2, kotlinx.serialization.internal.k.c, r15);
                r4 = r4 | 4;
                goto L16
            L17:
                r113 = r0.k(r1, r8);
                r4 = r4 | 2;
                goto L6
            L21:
                r7 = r15;
                r3 = r110;
                r18 = r111;
                r17 = r20;
                r13 = r11;
                r16 = r19;
                r14 = r113;
                r12 = r4;
                goto L22
            }

            public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull d r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                d.e(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                z1 r1 = z1.a;
                return new kotlinx.serialization.c[]{r1, r1, kotlinx.serialization.internal.k.c, r1, kotlinx.serialization.internal.i.a, kotlinx.serialization.internal.z0.a, new kotlinx.serialization.internal.f(r1)};
            }

            @Override // kotlinx.serialization.b
            public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
                return a(r1);
            }

            @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return b;
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                b(r1, (d) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return kotlinx.serialization.internal.g0.a.a(this);
            }
        }

        @Metadata
        public static final class b {

            @NotNull
            private String a;

            @NotNull
            private String b;

            @NotNull
            private byte[] c;

            @NotNull
            private String d;
            private boolean e;
            private long f;

            @NotNull
            private List<String> g;

            @Nullable
            private d h;

            public b() {
                this.a = "";
                this.b = "";
                this.c = new byte[0];
                this.d = "";
                this.g = kotlin.collections.r.m();
            }

            @NotNull
            public final d a() {
                d r0 = this.h;
                if (r0 == null) goto L5;
                return r0;
            L5:
                return new d(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
            }

            @NotNull
            public final b b(@NotNull String r2) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
                this.b = r2;
                return this;
            }

            @NotNull
            public final b c(@NotNull String r2) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.ICON);
                this.d = r2;
                return this;
            }

            @NotNull
            public final b d(@NotNull byte[] r2) {
                Intrinsics.checkNotNullParameter(r2, "payload");
                this.c = r2;
                return this;
            }

            @NotNull
            public final b e(@NotNull String r2) {
                Intrinsics.checkNotNullParameter(r2, "title");
                this.a = r2;
                return this;
            }
        }

        @Metadata
        public static final class c {
            private c() {
            }

            public /* synthetic */ c(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final b a() {
                return new b();
            }

            @NotNull
            public final kotlinx.serialization.c<d> serializer() {
                return a.a;
            }
        }

        static {
            Companion = new c(null);
        }

        public d() {
            this(null, null, null, null, false, 0, null, 127, null);
        }

        @Deprecated
        public /* synthetic */ d(int r3, @ProtoNumber(number = 1) String r4, @ProtoNumber(number = 2) String r5, @ProtoNumber(number = 3) byte[] r6, @ProtoNumber(number = 4) String r7, @ProtoNumber(number = 5) boolean r8, @ProtoNumber(number = 6) long r9, @ProtoNumber(number = 7) List r11, u1 r12) {
            if ((r3 & 0) == 0) goto L6;
            kotlinx.serialization.internal.k1.a(r3, 0, a.a.getDescriptor());
        L6:
            if ((r3 & 1) != 0) goto L8;
            this.a = "";
        L10:
            if ((r3 & 2) != 0) goto L12;
            this.b = "";
        L14:
            if ((r3 & 4) != 0) goto L16;
            this.c = new byte[0];
        L18:
            if ((r3 & 8) != 0) goto L20;
            this.d = "";
        L22:
            if ((r3 & 16) != 0) goto L24;
            this.e = false;
        L26:
            if ((r3 & 32) != 0) goto L28;
            this.f = 0;
        L30:
            if ((r3 & 64) != 0) goto L32;
            this.g = kotlin.collections.r.m();
            return;
        L32:
            this.g = r11;
            return;
        L28:
            this.f = r9;
            goto L30
        L24:
            this.e = r8;
            goto L26
        L20:
            this.d = r7;
            goto L22
        L16:
            this.c = r6;
            goto L18
        L12:
            this.b = r5;
            goto L14
        L8:
            this.a = r4;
            goto L10
        }

        public d(@NotNull String r2, @NotNull String r3, @NotNull byte[] r4, @NotNull String r5, boolean r6, long r7, @NotNull List<String> r9) {
            Intrinsics.checkNotNullParameter(r2, "title");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
            Intrinsics.checkNotNullParameter(r4, "payload");
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.ICON);
            Intrinsics.checkNotNullParameter(r9, "statsTags");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r9;
        }

        public /* synthetic */ d(String r9, String r10, byte[] r11, String r12, boolean r13, long r14, List r16, int r17, DefaultConstructorMarker r18) {
            String r1 = "";
            if ((r17 & 1) == 0) goto L5;
            String r0 = "";
        L7:
            if ((r17 & 2) == 0) goto L9;
            String r2 = "";
        L10:
            boolean r4 = false;
            if ((r17 & 4) == 0) goto L13;
            byte[] r3 = new byte[0];
        L15:
            if ((r17 & 8) != 0) goto L19;
            r1 = r12;
        L19:
            if ((r17 & 16) != 0) goto L23;
            r4 = r13;
        L23:
            if ((r17 & 32) == 0) goto L25;
            long r5 = 0;
        L27:
            if ((r17 & 64) == 0) goto L29;
            List r7 = kotlin.collections.r.m();
        L30:
            this(r0, r2, r3, r1, r4, r5, r7);
            return;
        L29:
            r7 = r16;
            goto L30
        L25:
            r5 = r14;
            goto L27
        L13:
            r3 = r11;
            goto L15
        L9:
            r2 = r10;
            goto L10
        L5:
            r0 = r9;
            goto L7
        }

        @JvmStatic
        public static final void e(@NotNull d r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
            Intrinsics.checkNotNullParameter(r8, "self");
            Intrinsics.checkNotNullParameter(r9, "output");
            Intrinsics.checkNotNullParameter(r10, "serialDesc");
            boolean r0 = false;
            if (r9.E(r10, 0) == false) goto L6;
        L4:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            r9.C(r10, 0, r8.a);
        L12:
            if (r9.E(r10, 1) == false) goto L15;
        L13:
            boolean r2 = true;
        L18:
            if (r2 == false) goto L21;
            r9.C(r10, 1, r8.b);
        L21:
            if (r9.E(r10, 2) == false) goto L24;
        L22:
            boolean r4 = true;
        L27:
            if (r4 == false) goto L30;
            r9.h0(r10, 2, kotlinx.serialization.internal.k.c, r8.c);
        L30:
            if (r9.E(r10, 3) == false) goto L33;
        L31:
            boolean r3 = true;
        L36:
            if (r3 == false) goto L39;
            r9.C(r10, 3, r8.d);
        L39:
            if (r9.E(r10, 4) == false) goto L42;
        L40:
            boolean r5 = true;
        L45:
            if (r5 == false) goto L48;
            r9.B(r10, 4, r8.e);
        L48:
            if (r9.E(r10, 5) == false) goto L51;
        L49:
            boolean r6 = true;
        L54:
            if (r6 == false) goto L57;
            r9.I(r10, 5, r8.f);
        L57:
            if (r9.E(r10, 6) == false) goto L60;
        L58:
            r0 = true;
        L62:
            if (r0 == false) goto L65;
            r9.h0(r10, 6, new kotlinx.serialization.internal.f(z1.a), r8.g);
            return;
        L65:
            return;
        L60:
            if (Intrinsics.c(r8.g, kotlin.collections.r.m()) == true) goto L62;
        L51:
            if (r8.f != 0) goto L49;
            r6 = false;
            goto L54
        L42:
            if (r8.e == true) goto L40;
            r5 = false;
            goto L45
        L33:
            if (Intrinsics.c(r8.d, "") == false) goto L31;
            r3 = false;
            goto L36
        L24:
            if (Intrinsics.c(r8.c, new byte[0]) == false) goto L22;
            r4 = false;
            goto L27
        L15:
            if (Intrinsics.c(r8.b, "") == false) goto L13;
            r2 = false;
            goto L18
        L6:
            if (Intrinsics.c(r8.a, "") == false) goto L4;
            r1 = false;
            goto L9
        }

        @NotNull
        public final String a() {
            return this.b;
        }

        @NotNull
        public final String b() {
            return this.d;
        }

        @NotNull
        public final byte[] c() {
            return this.c;
        }

        @NotNull
        public final String d() {
            return this.a;
        }
    }

    @Metadata
    @Serializable
    public static final class e {

        @NotNull
        public static final b Companion = null;
        private final boolean a;
        private final int b;
        private final int c;
        private final int d;

        @NotNull
        private final Map<Long, String> e;
        private final int f;

        @NotNull
        private final Map<String, String> g;

        @Metadata
        @Deprecated
        public static final class a implements kotlinx.serialization.internal.g0<e> {

            @NotNull
            public static final a a = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

            static {
                a r0 = new a();
                a = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ImProto.OsPushOptions", r0, 7);
                r1.l("enableOsPushLimit", true);
                r1.r(new ProtoNumber.Impl(1));
                r1.l("serviceType", true);
                r1.r(new ProtoNumber.Impl(2));
                r1.l("dayLimitOpt", true);
                r1.r(new ProtoNumber.Impl(3));
                r1.l("freqLimitOpt", true);
                r1.r(new ProtoNumber.Impl(4));
                r1.l("limitObjs", true);
                r1.r(new ProtoNumber.Impl(5));
                r1.l("sendCondition", true);
                r1.r(new ProtoNumber.Impl(6));
                r1.l("extensions", true);
                r1.r(new ProtoNumber.Impl(7));
                b = r1;
            }

            private a() {
            }

            @NotNull
            public e a(@NotNull kotlinx.serialization.encoding.e r22) {
                Intrinsics.checkNotNullParameter(r22, "decoder");
                kotlinx.serialization.descriptors.f r1 = getDescriptor();
                kotlinx.serialization.encoding.c r0 = r22.b(r1);
                int r3 = 6;
                if (r0.m() == false) goto L5;
                boolean r2 = r0.d0(r1, 0);
                int r9 = r0.h(r1, 1);
                int r8 = r0.h(r1, 2);
                int r5 = r0.h(r1, 3);
                kotlinx.serialization.internal.z0 r11 = kotlinx.serialization.internal.z0.a;
                z1 r12 = z1.a;
                Object r7 = r0.z(r1, 4, new kotlinx.serialization.internal.t0(r11, r12), null);
                int r4 = r0.h(r1, 5);
                Object r6 = r0.z(r1, 6, new kotlinx.serialization.internal.t0(r12, r12), null);
                boolean r13 = r2;
                int r18 = r4;
                int r16 = r5;
                int r15 = r8;
                int r14 = r9;
                int r17 = 127;
            L22:
                r0.c(r1);
                return new e(r17, r13, r14, r15, r16, (Map) r7, r18, (Map) r6, null);
            L5:
                Object r19 = null;
                Object r110 = null;
                boolean r10 = false;
                int r20 = 0;
                int r111 = 0;
                r17 = 0;
                r15 = 0;
                int r112 = 0;
                boolean r113 = true;
            L6:
                if (r113 == false) goto L21;
                int r114 = r0.S(r1);
                switch(r114) {
                    case -1: goto L20;
                    case 0: goto L17;
                    case 1: goto L16;
                    case 2: goto L15;
                    case 3: goto L14;
                    case 4: goto L13;
                    case 5: goto L12;
                    case 6: goto L11;
                    default: goto L10;
                };
            L10:
                throw new UnknownFieldException(r114);
            L20:
                r3 = 6;
                r113 = false;
                goto L6
            L11:
                z1 r21 = z1.a;
                r110 = r0.z(r1, r3, new kotlinx.serialization.internal.t0(r21, r21), r110);
                r17 = r17 | 64;
                goto L6
            L12:
                r20 = r0.h(r1, 5);
                r17 = r17 | 32;
                goto L6
            L13:
                r19 = r0.z(r1, 4, new kotlinx.serialization.internal.t0(kotlinx.serialization.internal.z0.a, z1.a), r19);
                r17 = r17 | 16;
            L18:
                r3 = 6;
                goto L6
            L14:
                r111 = r0.h(r1, 3);
                r17 = r17 | 8;
                goto L18
            L15:
                r15 = r0.h(r1, 2);
                r17 = r17 | 4;
                goto L18
            L16:
                r112 = r0.h(r1, 1);
                r17 = r17 | 2;
                goto L18
            L17:
                r10 = r0.d0(r1, 0);
                r17 = r17 | 1;
                goto L18
            L21:
                r18 = r20;
                r7 = r19;
                r6 = r110;
                r14 = r112;
                r13 = r10;
                r16 = r111;
                goto L22
            }

            public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull e r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                e.a(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                kotlinx.serialization.internal.p0 r1 = kotlinx.serialization.internal.p0.a;
                kotlinx.serialization.internal.z0 r3 = kotlinx.serialization.internal.z0.a;
                z1 r4 = z1.a;
                return new kotlinx.serialization.c[]{kotlinx.serialization.internal.i.a, r1, r1, r1, new kotlinx.serialization.internal.t0(r3, r4), r1, new kotlinx.serialization.internal.t0(r4, r4)};
            }

            @Override // kotlinx.serialization.b
            public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
                return a(r1);
            }

            @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return b;
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                b(r1, (e) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return kotlinx.serialization.internal.g0.a.a(this);
            }
        }

        @Metadata
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final kotlinx.serialization.c<e> serializer() {
                return a.a;
            }
        }

        static {
            Companion = new b(null);
        }

        public e() {
            this(false, 0, 0, 0, null, 0, null, 127, null);
        }

        @Deprecated
        public /* synthetic */ e(int r2, @ProtoNumber(number = 1) boolean r3, @ProtoNumber(number = 2) int r4, @ProtoNumber(number = 3) int r5, @ProtoNumber(number = 4) int r6, @ProtoNumber(number = 5) Map r7, @ProtoNumber(number = 6) int r8, @ProtoNumber(number = 7) Map r9, u1 r10) {
            if ((r2 & 0) == 0) goto L6;
            kotlinx.serialization.internal.k1.a(r2, 0, a.a.getDescriptor());
        L6:
            if ((r2 & 1) != 0) goto L8;
            this.a = false;
        L10:
            if ((r2 & 2) != 0) goto L12;
            this.b = 0;
        L14:
            if ((r2 & 4) != 0) goto L16;
            this.c = 0;
        L18:
            if ((r2 & 8) != 0) goto L20;
            this.d = 0;
        L22:
            if ((r2 & 16) != 0) goto L24;
            this.e = kotlin.collections.j0.h();
        L26:
            if ((r2 & 32) != 0) goto L28;
            this.f = 0;
        L30:
            if ((r2 & 64) != 0) goto L32;
            this.g = kotlin.collections.j0.h();
            return;
        L32:
            this.g = r9;
            return;
        L28:
            this.f = r8;
            goto L30
        L24:
            this.e = r7;
            goto L26
        L20:
            this.d = r6;
            goto L22
        L16:
            this.c = r5;
            goto L18
        L12:
            this.b = r4;
            goto L14
        L8:
            this.a = r3;
            goto L10
        }

        public e(boolean r2, int r3, int r4, int r5, @NotNull Map<Long, String> r6, int r7, @NotNull Map<String, String> r8) {
            Intrinsics.checkNotNullParameter(r6, "limitObjs");
            Intrinsics.checkNotNullParameter(r8, "extensions");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r8;
        }

        public /* synthetic */ e(boolean r6, int r7, int r8, int r9, Map r10, int r11, Map r12, int r13, DefaultConstructorMarker r14) {
            int r0 = 0;
            if ((r13 & 1) == 0) goto L5;
            boolean r15 = false;
        L7:
            if ((r13 & 2) == 0) goto L9;
            int r1 = 0;
        L11:
            if ((r13 & 4) == 0) goto L13;
            int r2 = 0;
        L15:
            if ((r13 & 8) == 0) goto L17;
            int r3 = 0;
        L19:
            if ((r13 & 16) == 0) goto L21;
            r10 = kotlin.collections.j0.h();
        L21:
            Map r4 = r10;
            if ((r13 & 32) != 0) goto L26;
            r0 = r11;
        L26:
            if ((r13 & 64) == 0) goto L28;
            r12 = kotlin.collections.j0.h();
        L28:
            Map r16 = r12;
            this(r15, r1, r2, r3, r4, r0, r16);
            return;
        L17:
            r3 = r9;
            goto L19
        L13:
            r2 = r8;
            goto L15
        L9:
            r1 = r7;
            goto L11
        L5:
            r15 = r6;
            goto L7
        }

        @JvmStatic
        public static final void a(@NotNull e r6, @NotNull kotlinx.serialization.encoding.d r7, @NotNull kotlinx.serialization.descriptors.f r8) {
            Intrinsics.checkNotNullParameter(r6, "self");
            Intrinsics.checkNotNullParameter(r7, "output");
            Intrinsics.checkNotNullParameter(r8, "serialDesc");
            boolean r0 = false;
            if (r7.E(r8, 0) == false) goto L6;
        L4:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            r7.B(r8, 0, r6.a);
        L12:
            if (r7.E(r8, 1) == false) goto L15;
        L13:
            boolean r2 = true;
        L18:
            if (r2 == false) goto L21;
            r7.y(r8, 1, r6.b);
        L21:
            if (r7.E(r8, 2) == false) goto L24;
        L22:
            boolean r3 = true;
        L27:
            if (r3 == false) goto L30;
            r7.y(r8, 2, r6.c);
        L30:
            if (r7.E(r8, 3) == false) goto L33;
        L31:
            boolean r4 = true;
        L36:
            if (r4 == false) goto L39;
            r7.y(r8, 3, r6.d);
        L39:
            if (r7.E(r8, 4) == false) goto L42;
        L40:
            boolean r5 = true;
        L45:
            if (r5 == false) goto L48;
            r7.h0(r8, 4, new kotlinx.serialization.internal.t0(kotlinx.serialization.internal.z0.a, z1.a), r6.e);
        L48:
            if (r7.E(r8, 5) == false) goto L51;
        L49:
            boolean r9 = true;
        L54:
            if (r9 == false) goto L57;
            r7.y(r8, 5, r6.f);
        L57:
            if (r7.E(r8, 6) == false) goto L60;
        L58:
            r0 = true;
        L62:
            if (r0 == false) goto L65;
            z1 r10 = z1.a;
            r7.h0(r8, 6, new kotlinx.serialization.internal.t0(r10, r10), r6.g);
            return;
        L65:
            return;
        L60:
            if (Intrinsics.c(r6.g, kotlin.collections.j0.h()) == true) goto L62;
        L51:
            if (r6.f != 0) goto L49;
            r9 = false;
            goto L54
        L42:
            if (Intrinsics.c(r6.e, kotlin.collections.j0.h()) == false) goto L40;
            r5 = false;
            goto L45
        L33:
            if (r6.d != 0) goto L31;
            r4 = false;
            goto L36
        L24:
            if (r6.c != 0) goto L22;
            r3 = false;
            goto L27
        L15:
            if (r6.b != 0) goto L13;
            r2 = false;
            goto L18
        L6:
            if (r6.a == true) goto L4;
            r1 = false;
            goto L9
        }
    }

    @Metadata
    public /* synthetic */ class f {
        public static final /* synthetic */ int[] a = null;
        public static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[Action.values().length];
            r0[Action.kUnKnown.ordinal()] = 1;
            r0[Action.kLogin.ordinal()] = 2;
            r0[Action.kLogout.ordinal()] = 3;
            r0[Action.kPingOverTime.ordinal()] = 4;
            r0[Action.kPullMsg.ordinal()] = 5;
            r0[Action.kReversePullMsg.ordinal()] = 6;
            r0[Action.kMsgNotify.ordinal()] = 7;
            r0[Action.kP2PChat.ordinal()] = 8;
            r0[Action.kGroupChat.ordinal()] = 9;
            r0[Action.kFanoutAppSessionChat.ordinal()] = 10;
            r0[Action.kRevokeAppSessionChat.ordinal()] = 11;
            r0[Action.kMultiCastAppSessionChat.ordinal()] = 12;
            r0[Action.kModifyAppSessionChat.ordinal()] = 13;
            r0[Action.kChatMessageModified.ordinal()] = 14;
            r0[Action.kBatchP2PChat.ordinal()] = 15;
            r0[Action.kMultiCastP2PChat.ordinal()] = 16;
            r0[Action.kBatchAppSessionChat.ordinal()] = 17;
            r0[Action.kBroadCastAppSessionChat.ordinal()] = 18;
            r0[Action.kBroadCastP2PChat.ordinal()] = 19;
            r0[Action.kInsertChatHistory.ordinal()] = 20;
            r0[Action.kAppSessionChat.ordinal()] = 21;
            r0[Action.kModifyP2PChat.ordinal()] = 22;
            r0[Action.kRevokeP2PChat.ordinal()] = 23;
            r0[Action.kModifyGroupChat.ordinal()] = 24;
            r0[Action.kRevokeGroupChat.ordinal()] = 25;
            r0[Action.kReadP2PChat.ordinal()] = 26;
            r0[Action.kModifyP2PChatAttr.ordinal()] = 27;
            r0[Action.kListBuddy.ordinal()] = 28;
            r0[Action.kAddBuddy.ordinal()] = 29;
            r0[Action.kAcceptAddBuddy.ordinal()] = 30;
            r0[Action.kRejectAddBuddy.ordinal()] = 31;
            r0[Action.kDelBuddy.ordinal()] = 32;
            r0[Action.kNotifyAddBuddy.ordinal()] = 33;
            r0[Action.kNotifyAcceptAddBuddy.ordinal()] = 34;
            r0[Action.kNotifyRejectAddBuddy.ordinal()] = 35;
            r0[Action.kNotifyBuddyAdded.ordinal()] = 36;
            r0[Action.kNotifyBuddyDeleted.ordinal()] = 37;
            r0[Action.kNotifyBlacklistAddedRequest.ordinal()] = 38;
            r0[Action.kNotifyBlacklistRemovedRequest.ordinal()] = 39;
            r0[Action.kCreateGroup.ordinal()] = 40;
            r0[Action.kDismissGroup.ordinal()] = 41;
            r0[Action.kJoinGroup.ordinal()] = 42;
            r0[Action.kProcessJoinGroup.ordinal()] = 43;
            r0[Action.kInviteToGroup.ordinal()] = 44;
            r0[Action.kProcessInviteToGroup.ordinal()] = 45;
            r0[Action.kPullInGroup.ordinal()] = 46;
            r0[Action.kQuitGroup.ordinal()] = 47;
            r0[Action.kKickOutOfGroup.ordinal()] = 48;
            r0[Action.kSetGroupProperties.ordinal()] = 49;
            r0[Action.kDelGroupProperties.ordinal()] = 50;
            r0[Action.kSetGroupMemberProperties.ordinal()] = 51;
            r0[Action.kDelGroupMemberProperties.ordinal()] = 52;
            r0[Action.kQueryGroupList.ordinal()] = 53;
            r0[Action.kGetGroupList.ordinal()] = 54;
            r0[Action.kQueryGroupMembers.ordinal()] = 55;
            r0[Action.kGetGroupMembers.ordinal()] = 56;
            r0[Action.kNotifyGroupCreated.ordinal()] = 57;
            r0[Action.kNotifyGroupDismissed.ordinal()] = 58;
            r0[Action.kNotifyJoinGroupRequest.ordinal()] = 59;
            r0[Action.kNotifyJoinGroupResult.ordinal()] = 60;
            r0[Action.kNotifyInviteToGroupRequest.ordinal()] = 61;
            r0[Action.kNotifyInviteToGroupResult.ordinal()] = 62;
            r0[Action.kNotifyAddGroupMembersResult.ordinal()] = 63;
            r0[Action.kNotifyQuitedGroup.ordinal()] = 64;
            r0[Action.kNotifyRemoveGroupMembersResult.ordinal()] = 65;
            r0[Action.kNotifyGroupPropertiesUpdated.ordinal()] = 66;
            r0[Action.kNotifyGroupPropertiesDeleted.ordinal()] = 67;
            r0[Action.kNotifyGroupMemberPropertiesUpdated.ordinal()] = 68;
            r0[Action.kNotifyGroupMemberPropertiesDeleted.ordinal()] = 69;
            r0[Action.kP2PNotify.ordinal()] = 70;
            r0[Action.kBatchNotify.ordinal()] = 71;
            r0[Action.kGroupNotify.ordinal()] = 72;
            r0[Action.kNotifyNewChatAdded.ordinal()] = 73;
            r0[Action.kNotifyChatAttrChanged.ordinal()] = 74;
            r0[Action.kNotifyChatDeleted.ordinal()] = 75;
            r0[Action.kNotifySignalMessage.ordinal()] = 76;
            a = r0;
            int[] r1 = new int[RevokeOption.values().length];
            r1[RevokeOption.kRemoveMessage.ordinal()] = 1;
            r1[RevokeOption.kMarkMessage.ordinal()] = 2;
            b = r1;
        }
    }

    static {
        a = new ImProto();
    }

    private ImProto() {
    }

    @NotNull
    public final Action a(int r2) {
        if (r2 == 0) goto L101;
        if (r2 == 1) goto L176;
        if (r2 == 2) goto L175;
        if (r2 == 1000) goto L174;
        if (r2 == 1001) goto L173;
        if (r2 == 3019) goto L172;
        if (r2 == 3020) goto L171;
        if (r2 == 4200) goto L170;
        if (r2 == 4201) goto L169;
        switch(r2) {
            case 2000: goto L168;
            case 3000: goto L167;
            case 3001: goto L166;
            case 3002: goto L165;
            case 3003: goto L164;
            case 3004: goto L163;
            case 3005: goto L162;
            case 3006: goto L161;
            case 3007: goto L160;
            case 3008: goto L159;
            case 3009: goto L158;
            case 3010: goto L157;
            case 3011: goto L156;
            case 3012: goto L155;
            case 3013: goto L154;
            case 3014: goto L153;
            case 3015: goto L152;
            case 3016: goto L151;
            case 3017: goto L150;
            case 6000: goto L149;
            case 6001: goto L148;
            case 6002: goto L147;
            case 7000: goto L146;
            case 7001: goto L145;
            case 7002: goto L144;
            case 1000000: goto L143;
            default: goto L20;
        };
    L20:
        switch(r2) {
            case 4000: goto L142;
            case 4001: goto L141;
            case 4002: goto L140;
            case 4003: goto L139;
            case 4004: goto L138;
            default: goto L21;
        };
    L21:
        switch(r2) {
            case 4100: goto L137;
            case 4101: goto L136;
            case 4102: goto L135;
            case 4103: goto L134;
            case 4104: goto L133;
            default: goto L22;
        };
    L22:
        switch(r2) {
            case 5000: goto L132;
            case 5001: goto L131;
            case 5002: goto L130;
            case 5003: goto L129;
            case 5004: goto L128;
            case 5005: goto L127;
            case 5006: goto L126;
            case 5007: goto L125;
            case 5008: goto L124;
            case 5009: goto L123;
            case 5010: goto L122;
            case 5011: goto L121;
            case 5012: goto L120;
            default: goto L23;
        };
    L23:
        switch(r2) {
            case 5100: goto L119;
            case 5101: goto L118;
            case 5102: goto L117;
            case 5103: goto L116;
            default: goto L24;
        };
    L24:
        switch(r2) {
            case 5200: goto L115;
            case 5201: goto L114;
            case 5202: goto L113;
            case 5203: goto L112;
            case 5204: goto L111;
            case 5205: goto L110;
            case 5206: goto L109;
            case 5207: goto L108;
            case 5208: goto L107;
            case 5209: goto L106;
            case 5210: goto L105;
            case 5211: goto L104;
            case 5212: goto L103;
            default: goto L102;
        };
    L102:
        return Action.kUnKnown;
    L103:
        return Action.kNotifyGroupMemberPropertiesDeleted;
    L104:
        return Action.kNotifyGroupMemberPropertiesUpdated;
    L105:
        return Action.kNotifyGroupPropertiesDeleted;
    L106:
        return Action.kNotifyGroupPropertiesUpdated;
    L107:
        return Action.kNotifyRemoveGroupMembersResult;
    L108:
        return Action.kNotifyQuitedGroup;
    L109:
        return Action.kNotifyAddGroupMembersResult;
    L110:
        return Action.kNotifyInviteToGroupResult;
    L111:
        return Action.kNotifyInviteToGroupRequest;
    L112:
        return Action.kNotifyJoinGroupResult;
    L113:
        return Action.kNotifyJoinGroupRequest;
    L114:
        return Action.kNotifyGroupDismissed;
    L115:
        return Action.kNotifyGroupCreated;
    L116:
        return Action.kGetGroupMembers;
    L117:
        return Action.kQueryGroupMembers;
    L118:
        return Action.kGetGroupList;
    L119:
        return Action.kQueryGroupList;
    L120:
        return Action.kDelGroupMemberProperties;
    L121:
        return Action.kSetGroupMemberProperties;
    L122:
        return Action.kDelGroupProperties;
    L123:
        return Action.kSetGroupProperties;
    L124:
        return Action.kKickOutOfGroup;
    L125:
        return Action.kQuitGroup;
    L126:
        return Action.kPullInGroup;
    L127:
        return Action.kProcessInviteToGroup;
    L128:
        return Action.kInviteToGroup;
    L129:
        return Action.kProcessJoinGroup;
    L130:
        return Action.kJoinGroup;
    L131:
        return Action.kDismissGroup;
    L132:
        return Action.kCreateGroup;
    L133:
        return Action.kNotifyBuddyDeleted;
    L134:
        return Action.kNotifyBuddyAdded;
    L135:
        return Action.kNotifyRejectAddBuddy;
    L136:
        return Action.kNotifyAcceptAddBuddy;
    L137:
        return Action.kNotifyAddBuddy;
    L138:
        return Action.kDelBuddy;
    L139:
        return Action.kRejectAddBuddy;
    L140:
        return Action.kAcceptAddBuddy;
    L141:
        return Action.kAddBuddy;
    L142:
        return Action.kListBuddy;
    L143:
        return Action.kNotifySignalMessage;
    L144:
        return Action.kNotifyChatDeleted;
    L145:
        return Action.kNotifyChatAttrChanged;
    L146:
        return Action.kNotifyNewChatAdded;
    L147:
        return Action.kGroupNotify;
    L148:
        return Action.kBatchNotify;
    L149:
        return Action.kP2PNotify;
    L150:
        return Action.kRevokeGroupChat;
    L151:
        return Action.kModifyGroupChat;
    L152:
        return Action.kRevokeP2PChat;
    L153:
        return Action.kModifyP2PChat;
    L154:
        return Action.kAppSessionChat;
    L155:
        return Action.kInsertChatHistory;
    L156:
        return Action.kBroadCastP2PChat;
    L157:
        return Action.kBroadCastAppSessionChat;
    L158:
        return Action.kBatchAppSessionChat;
    L159:
        return Action.kMultiCastP2PChat;
    L160:
        return Action.kBatchP2PChat;
    L161:
        return Action.kChatMessageModified;
    L162:
        return Action.kModifyAppSessionChat;
    L163:
        return Action.kMultiCastAppSessionChat;
    L164:
        return Action.kRevokeAppSessionChat;
    L165:
        return Action.kFanoutAppSessionChat;
    L166:
        return Action.kGroupChat;
    L167:
        return Action.kP2PChat;
    L168:
        return Action.kMsgNotify;
    L169:
        return Action.kNotifyBlacklistRemovedRequest;
    L170:
        return Action.kNotifyBlacklistAddedRequest;
    L171:
        return Action.kModifyP2PChatAttr;
    L172:
        return Action.kReadP2PChat;
    L173:
        return Action.kReversePullMsg;
    L174:
        return Action.kPullMsg;
    L175:
        return Action.kPingOverTime;
    L176:
        return Action.kLogout;
    L101:
        return Action.kLogin;
    }

    @NotNull
    public final Attribute b(int r7) {
        Attribute[] r0 = Attribute.values();
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L11;
        Attribute r4 = r0[r3];
        if (r4.getValue() != r7) goto L7;
        boolean r5 = true;
    L8:
        if (r5 == true) goto L12;
        r3 = r3 + 1;
    L12:
        if (r4 == null) goto L14;
        return r4;
    L14:
        return Attribute.kAccept;
    L7:
        r5 = false;
        goto L8
    L11:
        r4 = null;
        goto L12
    }

    @NotNull
    public final RevokeType c(int r7) {
        RevokeType[] r0 = RevokeType.values();
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L11;
        RevokeType r4 = r0[r3];
        if (r4.getValue() != r7) goto L7;
        boolean r5 = true;
    L8:
        if (r5 == true) goto L12;
        r3 = r3 + 1;
    L12:
        if (r4 == null) goto L14;
        return r4;
    L14:
        return RevokeType.kUserRevoke;
    L7:
        r5 = false;
        goto L8
    L11:
        r4 = null;
        goto L12
    }

    public final int d(@NotNull Action r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        switch(f.a[r2.ordinal()]) {
            case 1: goto L81;
            case 2: goto L80;
            case 3: goto L79;
            case 4: goto L78;
            case 5: goto L77;
            case 6: goto L76;
            case 7: goto L75;
            case 8: goto L74;
            case 9: goto L73;
            case 10: goto L72;
            case 11: goto L71;
            case 12: goto L70;
            case 13: goto L69;
            case 14: goto L68;
            case 15: goto L67;
            case 16: goto L66;
            case 17: goto L65;
            case 18: goto L64;
            case 19: goto L63;
            case 20: goto L62;
            case 21: goto L61;
            case 22: goto L60;
            case 23: goto L59;
            case 24: goto L58;
            case 25: goto L57;
            case 26: goto L56;
            case 27: goto L55;
            case 28: goto L54;
            case 29: goto L53;
            case 30: goto L52;
            case 31: goto L51;
            case 32: goto L50;
            case 33: goto L49;
            case 34: goto L48;
            case 35: goto L47;
            case 36: goto L46;
            case 37: goto L45;
            case 38: goto L44;
            case 39: goto L43;
            case 40: goto L42;
            case 41: goto L41;
            case 42: goto L40;
            case 43: goto L39;
            case 44: goto L38;
            case 45: goto L37;
            case 46: goto L36;
            case 47: goto L35;
            case 48: goto L34;
            case 49: goto L33;
            case 50: goto L32;
            case 51: goto L31;
            case 52: goto L30;
            case 53: goto L29;
            case 54: goto L28;
            case 55: goto L27;
            case 56: goto L26;
            case 57: goto L25;
            case 58: goto L24;
            case 59: goto L23;
            case 60: goto L22;
            case 61: goto L21;
            case 62: goto L20;
            case 63: goto L19;
            case 64: goto L18;
            case 65: goto L17;
            case 66: goto L16;
            case 67: goto L15;
            case 68: goto L14;
            case 69: goto L13;
            case 70: goto L12;
            case 71: goto L11;
            case 72: goto L10;
            case 73: goto L9;
            case 74: goto L8;
            case 75: goto L7;
            case 76: goto L6;
            default: goto L5;
        };
    L6:
        return 1000000;
    L7:
        return AdError.LOAD_CALLED_WHILE_SHOWING_AD;
    L8:
        return AdError.SHOW_CALLED_BEFORE_LOAD_ERROR_CODE;
    L9:
        return 7000;
    L10:
        return 6002;
    L11:
        return 6001;
    L12:
        return 6000;
    L13:
        return 5212;
    L14:
        return 5211;
    L15:
        return 5210;
    L16:
        return 5209;
    L17:
        return 5208;
    L18:
        return 5207;
    L19:
        return 5206;
    L20:
        return 5205;
    L21:
        return 5204;
    L22:
        return 5203;
    L23:
        return 5202;
    L24:
        return 5201;
    L25:
        return 5200;
    L26:
        return 5103;
    L27:
        return 5102;
    L28:
        return 5101;
    L29:
        return 5100;
    L30:
        return 5012;
    L31:
        return 5011;
    L32:
        return 5010;
    L33:
        return 5009;
    L34:
        return 5008;
    L35:
        return 5007;
    L36:
        return 5006;
    L37:
        return 5005;
    L38:
        return 5004;
    L39:
        return 5003;
    L40:
        return 5002;
    L41:
        return 5001;
    L42:
        return AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
    L43:
        return 4201;
    L44:
        return 4200;
    L45:
        return 4104;
    L46:
        return 4103;
    L47:
        return 4102;
    L48:
        return 4101;
    L49:
        return 4100;
    L50:
        return 4004;
    L51:
        return 4003;
    L52:
        return 4002;
    L53:
        return 4001;
    L54:
        return 4000;
    L55:
        return 3020;
    L56:
        return 3019;
    L57:
        return 3017;
    L58:
        return 3016;
    L59:
        return 3015;
    L60:
        return 3014;
    L61:
        return 3013;
    L62:
        return 3012;
    L63:
        return 3011;
    L64:
        return 3010;
    L65:
        return 3009;
    L66:
        return 3008;
    L67:
        return 3007;
    L68:
        return 3006;
    L69:
        return 3005;
    L70:
        return 3004;
    L71:
        return 3003;
    L72:
        return 3002;
    L73:
        return AdError.MEDIATION_ERROR_CODE;
    L74:
        return 3000;
    L75:
        return AdError.SERVER_ERROR_CODE;
    L76:
        return 1001;
    L77:
        return 1000;
    L78:
        return 2;
    L79:
        return 1;
    L80:
        return 0;
    L81:
        return -1;
    L5:
        throw new NoWhenBranchMatchedException();
    }

    public final int e(@NotNull RevokeOption r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        int r4 = f.b[r3.ordinal()];
        if (r4 != 1) goto L5;
        return 0;
    L5:
        if (r4 != 2) goto L8;
        return 1;
    L8:
        throw new NoWhenBranchMatchedException();
    }
}
