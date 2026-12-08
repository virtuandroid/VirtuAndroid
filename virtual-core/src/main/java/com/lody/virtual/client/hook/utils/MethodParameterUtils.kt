package com.lody.virtual.client.hook.utils

import android.os.Process
import com.lody.virtual.client.core.VirtualCore
import com.lody.virtual.helper.utils.ArrayUtils

/**
 * @author Lody
 */
object MethodParameterUtils {
    @JvmStatic
    fun <T> getFirstParam(args: Array<Any?>?, tClass: Class<T?>?): T? {
        if (args == null) {
            return null
        }
        val index = ArrayUtils.indexOfFirst(args, tClass)
        if (index != -1) {
            return args[index] as T?
        }
        return null
    }

    @JvmStatic
    fun replaceFirstAppPkg(args: Array<Any?>?): String? {
        if (args == null) {
            return null
        }

        val index = ArrayUtils.indexOfFirst(args, String::class.java)

        if (index != -1) {
            val pkg = args[index] as String?
            args[index] = VirtualCore.get().hostPkg
            return pkg
        }
        return null
    }

    @JvmStatic
    fun replaceLastAppPkg(args: Array<Any?>): String? {
        val index = ArrayUtils.indexOfLast(args, String::class.java)
        if (index != -1) {
            val pkg = args[index] as String?
            args[index] = VirtualCore.get().hostPkg
            return pkg
        }
        return null
    }

    @JvmStatic
    fun replaceLastUid(args: Array<Any?>) {
        val index = ArrayUtils.indexOfLast(args, Int::class.java)
        if (index != -1) {
            val uid = args[index] as Int
            if (uid == Process.myUid()) {
                args[index] = VirtualCore.get().myUid()
            }
        }
    }

    @JvmStatic
    fun replaceSequenceAppPkg(args: Array<Any?>, sequence: Int): String? {
        val index = ArrayUtils.indexOf(args, String::class.java, sequence)
        if (index != -1) {
            val pkg = args[index] as String?
            args[index] = VirtualCore.get().hostPkg
            return pkg
        }
        return null
    }

    @JvmStatic
    fun getAllInterface(clazz: Class<*>): Array<Class<*>?> {
        val classes = HashSet<Class<*>?>()
        getAllInterfaces(clazz, classes)
        val result = arrayOfNulls<Class<*>>(classes.size)
        classes.toArray(result)
        return result
    }

    @JvmStatic
    fun getAllInterfaces(clazz: Class<*>, interfaceCollection: HashSet<Class<*>?>) {
        val classes = clazz.getInterfaces()
        if (classes.size != 0) {
            interfaceCollection.addAll(listOf<Class<*>?>(*classes))
        }
        if (clazz.getSuperclass() != Any::class.java) {
            getAllInterfaces(clazz.getSuperclass(), interfaceCollection)
        }
    }
}
