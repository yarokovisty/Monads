package io.yarokovisty.monads.either

data class User(val email: String, val password: String)

sealed interface CreateUserError {
    object InvalidEmail : CreateUserError
    object WeakPassword : CreateUserError
    object UserAlreadyExists : CreateUserError
}

fun validateEmail(email: String): Either<CreateUserError, String> =
    if (email.contains("@")) Either.right(email)
    else Either.left(CreateUserError.InvalidEmail)

fun validatePassword(password: String): Either<CreateUserError, String> =
    if (password.length >= 6) Either.right(password)
    else Either.left(CreateUserError.WeakPassword)

fun checkUserExists(email: String): Either<CreateUserError, String> =
    if (email == "test@mail.com") Either.left(CreateUserError.UserAlreadyExists)
    else Either.right(email)

fun saveUser(email: String, password: String): Either<CreateUserError, User> =
    Either.right(User(email, password))

fun createUser(email: String, password: String): Either<CreateUserError, User> =
    validateEmail(email)
        .flatMap { validEmail ->
            validatePassword(password)
                .flatMap {
                    checkUserExists(validEmail)
                        .flatMap {
                            saveUser(validEmail, password)
                        }
                }
        }

fun sample() {
    val result = createUser("user@mail.com", "123456")

    val response = result.fold(
        onLeft = { error ->
            when (error) {
                CreateUserError.InvalidEmail -> "Invalid email"
                CreateUserError.WeakPassword -> "Weak password"
                CreateUserError.UserAlreadyExists -> "User exists"
            }
        },
        onRight = { user ->
            "User created: ${user.email}"
        }
    )

    println(result)
}
