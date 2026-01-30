## Issue description

This branch covers Grails 7.0.x which shows the same behaviour as Grails 6.2.3.

## What is expected to happen

When using a common abstract base class for both entities and command objects (injecting `Validateable`), the generated
GORM code (`id` and `version`) are injected into the domain class.

## What happens

When using a common abstract base class for both entities and command objects (injecting `Validateable`), the generated GORM code (`id` and `version`) are injected into the base class, and not into the entity object as expected.

This results in a validation error on the command object on the fields `id` and `version`, even though they should not be part of the command object.

Example: 

Base class:
```groovy
abstract class BaseFoo  {
    String foo
}
```

Domain class:
```groovy
class Foo extends BaseFoo {
    
    static constraints = {
        foo nullable: false
    }
}
```

Command class:
Domain class:

```groovy
class FooCommand extends BaseFoo implements Validateable {
    
    static constraints = {
        foo nullable: false
    }
}
```

The decompiled `BaseFoo.class` contains `id` and `version` fields.

```java   
public abstract class BaseFoo implements GroovyObject {
    private String foo;
    Long id;
    Long version;
    
    // Getters and setters are generated into the base class as well.
}
```

## Steps to reproduce

`./gradlew clean test`

Should fail in `BaseFooSpec` with the errors object with the fields `id` and `version` errors set.

## Where it happens

Debugging the compile shows that `org.grails.compiler.gorm.GormEntityTransformation.injectIdProperty` finds the base class, in this case the `FooBase` class. It should stop at the class before the abstract class (in this case `Foo`), this would add the `id` and `version` fields to the `Foo` class, instead of the abstract base class.

## Impacted Grails versions

This is the test for Grails 6.2.3 (Gorm 8.1.2)

Branch '7.0.x' will be created for Grails 7.0.x.

