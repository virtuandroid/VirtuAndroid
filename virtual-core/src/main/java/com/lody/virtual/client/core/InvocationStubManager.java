package com.lody.virtual.client.core;

import static android.os.Build.VERSION_CODES.LOLLIPOP_MR1;
import static android.os.Build.VERSION_CODES.M;
import static android.os.Build.VERSION_CODES.N;
import static android.os.Build.VERSION_CODES.R;
import static android.os.Build.VERSION_CODES.TIRAMISU;

import android.os.Build;

import com.lody.virtual.client.hook.base.MethodInvocationProxy;
import com.lody.virtual.client.hook.base.MethodInvocationStub;
import com.lody.virtual.client.hook.base.MethodProxy;
import com.lody.virtual.client.hook.delegate.AppInstrumentation;
import com.lody.virtual.client.hook.proxies.account.AccountManagerStub;
import com.lody.virtual.client.hook.proxies.alarm.AlarmManagerStub;
import com.lody.virtual.client.hook.proxies.am.ActivityManagerStub;
import com.lody.virtual.client.hook.proxies.am.ActivityTaskManagerStub;
import com.lody.virtual.client.hook.proxies.am.HCallbackStub;
import com.lody.virtual.client.hook.proxies.am.TransactionHandlerStub;
import com.lody.virtual.client.hook.proxies.appops.AppOpsManagerStub;
import com.lody.virtual.client.hook.proxies.appwidget.AppWidgetManagerStub;
import com.lody.virtual.client.hook.proxies.audio.AudioManagerStub;
import com.lody.virtual.client.hook.proxies.backup.BackupManagerStub;
import com.lody.virtual.client.hook.proxies.battery.BatteryStatsStub;
import com.lody.virtual.client.hook.proxies.bluetooth.BluetoothStub;
import com.lody.virtual.client.hook.proxies.clipboard.ClipBoardStub;
import com.lody.virtual.client.hook.proxies.connectivity.ConnectivityStub;
import com.lody.virtual.client.hook.proxies.content.ContentServiceStub;
import com.lody.virtual.client.hook.proxies.context_hub.ContextHubServiceStub;
import com.lody.virtual.client.hook.proxies.devicepolicy.DevicePolicyManagerStub;
import com.lody.virtual.client.hook.proxies.display.DisplayStub;
import com.lody.virtual.client.hook.proxies.dropbox.DropBoxManagerStub;
import com.lody.virtual.client.hook.proxies.fingerprint.FingerprintManagerStub;
import com.lody.virtual.client.hook.proxies.graphics.GraphicsStatsStub;
import com.lody.virtual.client.hook.proxies.imms.MmsStub;
import com.lody.virtual.client.hook.proxies.input.InputMethodManagerStub;
import com.lody.virtual.client.hook.proxies.isms.ISmsStub;
import com.lody.virtual.client.hook.proxies.isub.ISubStub;
import com.lody.virtual.client.hook.proxies.job.JobServiceStub;
import com.lody.virtual.client.hook.proxies.libcore.LibCoreStub;
import com.lody.virtual.client.hook.proxies.locale.LocaleManagerStub;
import com.lody.virtual.client.hook.proxies.location.LocationManagerStub;
import com.lody.virtual.client.hook.proxies.media.router.MediaRouterServiceStub;
import com.lody.virtual.client.hook.proxies.media.session.SessionManagerStub;
import com.lody.virtual.client.hook.proxies.mount.MountServiceStub;
import com.lody.virtual.client.hook.proxies.net.VpnManagerStub;
import com.lody.virtual.client.hook.proxies.network.NetworkManagementStub;
import com.lody.virtual.client.hook.proxies.notification.NotificationManagerStub;
import com.lody.virtual.client.hook.proxies.nsd.NsdServiceStub;
import com.lody.virtual.client.hook.proxies.os.DeviceIdentifiersPolicyServiceStub;
import com.lody.virtual.client.hook.proxies.permission.PermissionManagerStub;
import com.lody.virtual.client.hook.proxies.persistent_data_block.PersistentDataBlockServiceStub;
import com.lody.virtual.client.hook.proxies.phonesubinfo.PhoneSubInfoStub;
import com.lody.virtual.client.hook.proxies.pm.LauncherAppsStub;
import com.lody.virtual.client.hook.proxies.pm.PackageManagerStub;
import com.lody.virtual.client.hook.proxies.power.PowerManagerStub;
import com.lody.virtual.client.hook.proxies.restriction.RestrictionStub;
import com.lody.virtual.client.hook.proxies.role.RoleManagerStub;
import com.lody.virtual.client.hook.proxies.search.SearchManagerStub;
import com.lody.virtual.client.hook.proxies.shortcut.ShortcutServiceStub;
import com.lody.virtual.client.hook.proxies.telecom.TelecomManagerStub;
import com.lody.virtual.client.hook.proxies.telephony.TelephonyRegistryStub;
import com.lody.virtual.client.hook.proxies.telephony.TelephonyStub;
import com.lody.virtual.client.hook.proxies.usage.UsageStatsManagerStub;
import com.lody.virtual.client.hook.proxies.user.UserManagerStub;
import com.lody.virtual.client.hook.proxies.vibrator.VibratorStub;
import com.lody.virtual.client.hook.proxies.vibrator.VibratorStubForS;
import com.lody.virtual.client.hook.proxies.view.AutoFillManagerStub;
import com.lody.virtual.client.hook.proxies.wifi.WifiManagerStub;
import com.lody.virtual.client.hook.proxies.wifi_scanner.WifiScannerStub;
import com.lody.virtual.client.hook.proxies.window.WindowManagerStub;
import com.lody.virtual.client.interfaces.IInjector;
import com.lody.virtual.helper.compat.BuildCompat;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Lody
 *
 */
public final class InvocationStubManager {

    private static final InvocationStubManager sInstance = new InvocationStubManager();
    private static boolean sInit;

	private final Map<Class<?>, IInjector> mInjectors = new HashMap<>(13);
	private final Map<Class<?>, IInjector> mLateInjectors = new HashMap<>(1);

	private InvocationStubManager() {
	}

	public static InvocationStubManager getInstance() {
		return sInstance;
	}

	void injectAll() throws Throwable {
		for (IInjector injector : mInjectors.values()) {
			injector.inject();
		}
		// XXX: Lazy inject the Instrumentation,
		addInjector(AppInstrumentation.getDefault());
	}

    public void injectAllLate() throws Throwable {
		for (IInjector injector : mLateInjectors.values()) {
			injector.inject();
		}
		// XXX: Lazy inject the Instrumentation,
		addInjector(AppInstrumentation.getDefault());
	}

    /**
	 * @return if the InvocationStubManager has been initialized.
	 */
	public boolean isInit() {
		return sInit;
	}


	public void init() throws Throwable {
		if (isInit()) {
			throw new IllegalStateException("InvocationStubManager Has been initialized.");
		}
		injectInternal();
		sInit = true;
	}

	private void injectInternal() throws Throwable {
		if (VirtualCore.get().isMainProcess()) {
			return;
		}
		if (VirtualCore.get().isServerProcess()) {
			addInjector(new ActivityManagerStub());
			addInjector(new PackageManagerStub());
			return;
		}
		if (VirtualCore.get().isVAppProcess()) {
			addInjector(new LibCoreStub());
			addInjector(new ActivityManagerStub());
			addInjector(new PackageManagerStub());
			if (Build.VERSION.SDK_INT >= 28) {
				addInjector(new TransactionHandlerStub());
			}
			addInjector(HCallbackStub.getDefault());
			addInjector(new ISmsStub());
			addInjector(new ISubStub());
			addInjector(new DropBoxManagerStub());
			addInjector(new NotificationManagerStub());
			addInjector(new LocationManagerStub());
			addInjector(new WindowManagerStub());
			addInjector(new ClipBoardStub());
			addInjector(new MountServiceStub());
			addInjector(new BackupManagerStub());
			addInjector(new TelephonyStub());
			addInjector(new TelephonyRegistryStub());
			addInjector(new PhoneSubInfoStub());
			addInjector(new PowerManagerStub());
			addInjector(new AppWidgetManagerStub());
			addInjector(new AccountManagerStub());
			addInjector(new AudioManagerStub());
			addInjector(new SearchManagerStub());
			addInjector(new ContentServiceStub());
			addInjector(new ConnectivityStub());

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
				addInjector(new VibratorStubForS());
			} else {
                addInjector(new VibratorStub());
            }
            addInjector(new WifiManagerStub());
			addInjector(new BluetoothStub());
			addInjector(new ContextHubServiceStub());
			addInjector(new UserManagerStub());

			addInjector(new DisplayStub());
			addInjector(new PersistentDataBlockServiceStub());
			addInjector(new InputMethodManagerStub());
			addInjector(new MmsStub());
			addInjector(new SessionManagerStub());
			addInjector(new JobServiceStub());
			addInjector(new NsdServiceStub());
			addInjector(new RestrictionStub());
			addInjector(new AlarmManagerStub());
			addInjector(new AppOpsManagerStub());
			addInjector(new MediaRouterServiceStub());
			if (Build.VERSION.SDK_INT >= LOLLIPOP_MR1) {
				addInjector(new GraphicsStatsStub());
				addInjector(new UsageStatsManagerStub());
				addInjector(new LauncherAppsStub());
			}
			if (Build.VERSION.SDK_INT >= M) {
				addInjector(new FingerprintManagerStub());
				addInjector(new NetworkManagementStub());
			}
            if (Build.VERSION.SDK_INT >= N) {
                addInjector(new WifiScannerStub());
                addInjector(new ShortcutServiceStub());
                addInjector(new DevicePolicyManagerStub());

                addInjector(new BatteryStatsStub());
            }
            if (BuildCompat.isOreo()) {
            	// This relies on ApplicationThread.getApplication(), which is only initialized later.
				addInjectorLate(new AutoFillManagerStub());
			}
            if (BuildCompat.isQ()) {
            	addInjector(new ActivityTaskManagerStub());

            	// http://aospxref.com/android-10.0.0_r47/xref/frameworks/base/core/java/android/os/IDeviceIdentifiersPolicyService.aidl#24
            	addInjector(new DeviceIdentifiersPolicyServiceStub());
			}
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                addInjector(new RoleManagerStub());
            }
            if (Build.VERSION.SDK_INT >= R) {
				addInjector(new PermissionManagerStub());
                addInjector(new VpnManagerStub());
			}
			if (Build.VERSION.SDK_INT >= TIRAMISU) {
				addInjector(new LocaleManagerStub());
			}

			addInjector(new TelecomManagerStub());
		}
	}

	private void addInjector(IInjector IInjector) {
		mInjectors.put(IInjector.getClass(), IInjector);
	}

    private void addInjectorLate(IInjector IInjector) {
		mLateInjectors.put(IInjector.getClass(), IInjector);
	}

	public <T extends IInjector> T findInjector(Class<T> clazz) {
        if (mInjectors.containsKey(clazz)) {
		    // noinspection unchecked
		    return (T) mInjectors.get(clazz);
        } else {
		    // noinspection unchecked
		    return (T) mLateInjectors.get(clazz);
        }
	}

	public <T extends IInjector> void checkEnv(Class<T> clazz) {
		IInjector IInjector = findInjector(clazz);
		if (IInjector != null && IInjector.isEnvBad()) {
			try {
				IInjector.inject();
			} catch (Throwable e) {
				e.printStackTrace();
			}
		}
	}

	public <T extends IInjector, H extends MethodInvocationStub> H getInvocationStub(Class<T> injectorClass) {
		T injector = findInjector(injectorClass);
		if (injector != null && injector instanceof MethodInvocationProxy) {
			// noinspection unchecked
			return (H) ((MethodInvocationProxy) injector).getInvocationStub();
		}
		return null;
	}


	/**
	 * Removes a specific proxied method from a specific IInjector
	 * @param injectorClass the injector that has a reference of the method
	 * @param methodName the name of the method to be removed
	 * @return true if the operation is successful, false otherwise
	 */
	public static <T extends IInjector, H extends MethodInvocationStub> boolean removeMethodProxy(Class<T> injectorClass, final String methodName) {
		H methodInvocationStub = InvocationStubManager.getInstance().getInvocationStub(injectorClass);
        if(methodInvocationStub == null) return false;
		return methodInvocationStub.removeMethodProxy(methodName) != null;
    }


	/**
	 * Adds a specific proxied method to a specific IInjector
	 * @param injectorClass the injector that will hold a reference of the method to be proxied
	 * @param proxy the MethodProxy object to be injected
	 * @return true if the operation is successful, false otherwise
	 */
	public static <T extends IInjector, H extends MethodInvocationStub> boolean insertMethodProxy(Class<T> injectorClass, MethodProxy proxy) {
		H methodInvocationStub = InvocationStubManager.getInstance().getInvocationStub(injectorClass);
		if(methodInvocationStub == null) return false;
		return methodInvocationStub.addMethodProxy(proxy) != null;
	}

}
